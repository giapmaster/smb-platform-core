package com.giaphd.core.smb.framework.mq.redis.core.interceptor;

import com.giaphd.core.smb.framework.mq.redis.core.message.AbstractRedisMessage;

/** Redis Message Interceptor. */
public interface RedisMessageInterceptor {

    default void sendMessageBefore(AbstractRedisMessage message) {
    }

    default void sendMessageAfter(AbstractRedisMessage message) {
    }

    default void consumeMessageBefore(AbstractRedisMessage message) {
    }

    default void consumeMessageAfter(AbstractRedisMessage message) {
    }

}





