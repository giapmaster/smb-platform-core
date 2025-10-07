package com.giaphd.core.smb.framework.mq.redis.core.pubsub;

import com.giaphd.core.smb.framework.mq.redis.core.message.AbstractRedisMessage;
import com.fasterxml.jackson.annotation.JsonIgnore;

/** No description provided. */
public abstract class AbstractRedisChannelMessage extends AbstractRedisMessage {

    /** No description provided. */
    @JsonIgnore 
    public String getChannel() {
        return getClass().getSimpleName();
    }

}





