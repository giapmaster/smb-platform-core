package com.giaphd.core.smb.framework.mq.redis.config;

import com.giaphd.core.smb.framework.mq.redis.core.RedisMQTemplate;
import com.giaphd.core.smb.framework.mq.redis.core.interceptor.RedisMessageInterceptor;
import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

/** No description provided. */
@Slf4j
@AutoConfiguration(after = SmbRedisAutoConfiguration.class)
public class SmbRedisMQProducerAutoConfiguration {

    @Bean
    public RedisMQTemplate redisMQTemplate(StringRedisTemplate redisTemplate,
                                           List<RedisMessageInterceptor> interceptors) {
        RedisMQTemplate redisMQTemplate = new RedisMQTemplate(redisTemplate);
        
        interceptors.forEach(redisMQTemplate::addInterceptor);
        return redisMQTemplate;
    }

}







