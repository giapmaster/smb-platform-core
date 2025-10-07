package com.giaphd.core.smb.framework.mq.redis.config;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.system.SystemUtil;
import com.giaphd.core.smb.framework.common.enums.DocumentEnum;
import com.giaphd.core.smb.framework.mq.redis.core.RedisMQTemplate;
import com.giaphd.core.smb.framework.mq.redis.core.job.RedisPendingMessageResendJob;
import com.giaphd.core.smb.framework.mq.redis.core.job.RedisStreamMessageCleanupJob;
import com.giaphd.core.smb.framework.mq.redis.core.pubsub.AbstractRedisChannelMessageListener;
import com.giaphd.core.smb.framework.mq.redis.core.stream.AbstractRedisStreamMessageListener;
import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisServerCommands;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;
import java.util.Properties;

/** No description provided. */
@Slf4j
@EnableScheduling 
@AutoConfiguration(after = SmbRedisAutoConfiguration.class)
public class SmbRedisMQConsumerAutoConfiguration {

    /** No description provided. */
    @Bean
    @ConditionalOnBean(AbstractRedisChannelMessageListener.class) 
    public RedisMessageListenerContainer redisMessageListenerContainer(
            RedisMQTemplate redisMQTemplate, List<AbstractRedisChannelMessageListener<?>> listeners) {
        
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        
        container.setConnectionFactory(redisMQTemplate.getRedisTemplate().getRequiredConnectionFactory());
        
        listeners.forEach(listener -> {
            listener.setRedisMQTemplate(redisMQTemplate);
            container.addMessageListener(listener, new ChannelTopic(listener.getChannel()));
            log.info("[redisMessageListenerContainer][æ³¨å†Œ Channel({}) å¯¹åº”çš„ç›‘å¬å™¨({})]",
                    listener.getChannel(), listener.getClass().getName());
        });
        return container;
    }

    /** No description provided. */
    @Bean
    @ConditionalOnBean(AbstractRedisStreamMessageListener.class) 
    public RedisPendingMessageResendJob redisPendingMessageResendJob(List<AbstractRedisStreamMessageListener<?>> listeners,
                                                                     RedisMQTemplate redisTemplate,
                                                                     RedissonClient redissonClient) {
        return new RedisPendingMessageResendJob(listeners, redisTemplate, redissonClient);
    }

    /** No description provided. */
    @Bean
    @ConditionalOnBean(AbstractRedisStreamMessageListener.class)
    public RedisStreamMessageCleanupJob redisStreamMessageCleanupJob(List<AbstractRedisStreamMessageListener<?>> listeners,
                                                                     RedisMQTemplate redisTemplate,
                                                                     RedissonClient redissonClient) {
        return new RedisStreamMessageCleanupJob(listeners, redisTemplate, redissonClient);
    }

    /** No description provided. */
    @Bean(initMethod = "start", destroyMethod = "stop")
    @ConditionalOnBean(AbstractRedisStreamMessageListener.class) 
    public StreamMessageListenerContainer<String, ObjectRecord<String, String>> redisStreamMessageListenerContainer(
            RedisMQTemplate redisMQTemplate, List<AbstractRedisStreamMessageListener<?>> listeners) {
        RedisTemplate<String, ?> redisTemplate = redisMQTemplate.getRedisTemplate();
        checkRedisVersion(redisTemplate);
        
        
        StreamMessageListenerContainer.StreamMessageListenerContainerOptions<String, ObjectRecord<String, String>> containerOptions =
                StreamMessageListenerContainer.StreamMessageListenerContainerOptions.builder()
                        .batchSize(10) 
                        .targetType(String.class) 
                        .build();
        
        StreamMessageListenerContainer<String, ObjectRecord<String, String>> container =
                StreamMessageListenerContainer.create(redisMQTemplate.getRedisTemplate().getRequiredConnectionFactory(), containerOptions);

        
        String consumerName = buildConsumerName();
        listeners.parallelStream().forEach(listener -> {
            log.info("[redisStreamMessageListenerContainer][å¼€å§‹æ³¨å†Œ StreamKey({}) å¯¹åº”çš„ç›‘å¬å™¨({})]",
                    listener.getStreamKey(), listener.getClass().getName());
            
            try {
                redisTemplate.opsForStream().createGroup(listener.getStreamKey(), listener.getGroup());
            } catch (Exception ignore) {
            }
            
            listener.setRedisMQTemplate(redisMQTemplate);
            
            Consumer consumer = Consumer.from(listener.getGroup(), consumerName);
            
            StreamOffset<String> streamOffset = StreamOffset.create(listener.getStreamKey(), ReadOffset.lastConsumed());
            
            StreamMessageListenerContainer.StreamReadRequestBuilder<String> builder = StreamMessageListenerContainer.StreamReadRequest
                    .builder(streamOffset).consumer(consumer)
                    .autoAcknowledge(false) 
                    .cancelOnError(throwable -> false); 
            container.register(builder.build(), listener);
            log.info("[redisStreamMessageListenerContainer][å®Œæˆæ³¨å†Œ StreamKey({}) å¯¹åº”çš„ç›‘å¬å™¨({})]",
                    listener.getStreamKey(), listener.getClass().getName());
        });
        return container;
    }

    /** build Consumer Name method. */
    public static String buildConsumerName() {
        return String.format("%s@%d", SystemUtil.getHostInfo().getAddress(), SystemUtil.getCurrentPID());
    }

    /** check Redis Version method. */
    public static void checkRedisVersion(RedisTemplate<String, ?> redisTemplate) {
        
        Properties info = redisTemplate.execute((RedisCallback<Properties>) RedisServerCommands::info);
        String version = MapUtil.getStr(info, "redis_version");
        
        int majorVersion = Integer.parseInt(StrUtil.subBefore(version, '.', false));
        if (majorVersion < 5) {
            throw new IllegalStateException(StrUtil.format("æ‚¨å½“å‰çš„ Redis ç‰ˆæœ¬ä¸º {}ï¼Œå°äºŽæœ€ä½Žè¦æ±‚çš„ 5.0.0 ç‰ˆæœ¬ï¼" +
                    "è¯·å‚è€ƒ {} æ–‡æ¡£è¿›è¡Œå®‰è£…ã€‚", version, DocumentEnum.REDIS_INSTALL.getUrl()));
        }
    }

}







