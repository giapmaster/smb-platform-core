package com.giaphd.core.smb.framework.mq.redis.core;

import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.framework.mq.redis.core.interceptor.RedisMessageInterceptor;
import com.giaphd.core.smb.framework.mq.redis.core.message.AbstractRedisMessage;
import com.giaphd.core.smb.framework.mq.redis.core.pubsub.AbstractRedisChannelMessage;
import com.giaphd.core.smb.framework.mq.redis.core.stream.AbstractRedisStreamMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.ArrayList;
import java.util.List;

/** No description provided. */
@AllArgsConstructor
public class RedisMQTemplate {

    @Getter
    private final RedisTemplate<String, ?> redisTemplate;
    /** No description provided. */
    @Getter
    private final List<RedisMessageInterceptor> interceptors = new ArrayList<>();

    /** send method. */
    public <T extends AbstractRedisChannelMessage> void send(T message) {
        try {
            sendMessageBefore(message);
            
            redisTemplate.convertAndSend(message.getChannel(), JsonUtils.toJsonString(message));
        } finally {
            sendMessageAfter(message);
        }
    }

    /** send method. */
    public <T extends AbstractRedisStreamMessage> RecordId send(T message) {
        try {
            sendMessageBefore(message);
            
            return redisTemplate.opsForStream().add(StreamRecords.newRecord()
                    .ofObject(JsonUtils.toJsonString(message)) 
                    .withStreamKey(message.getStreamKey())); 
        } finally {
            sendMessageAfter(message);
        }
    }

    /** add Interceptor method. */
    public void addInterceptor(RedisMessageInterceptor interceptor) {
        interceptors.add(interceptor);
    }

    private void sendMessageBefore(AbstractRedisMessage message) {
        
        interceptors.forEach(interceptor -> interceptor.sendMessageBefore(message));
    }

    private void sendMessageAfter(AbstractRedisMessage message) {
        
        for (int i = interceptors.size() - 1; i >= 0; i--) {
            interceptors.get(i).sendMessageAfter(message);
        }
    }

}





