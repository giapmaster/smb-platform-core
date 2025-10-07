package com.giaphd.core.smb.framework.mq.redis.core.stream;

import com.giaphd.core.smb.framework.mq.redis.core.message.AbstractRedisMessage;
import com.fasterxml.jackson.annotation.JsonIgnore;

/** No description provided. */
public abstract class AbstractRedisStreamMessage extends AbstractRedisMessage {

    /** No description provided. */
    @JsonIgnore 
    public String getStreamKey() {
        return getClass().getSimpleName();
    }

}





