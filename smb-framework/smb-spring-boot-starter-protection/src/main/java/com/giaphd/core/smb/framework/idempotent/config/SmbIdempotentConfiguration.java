package com.giaphd.core.smb.framework.idempotent.config;

import com.giaphd.core.smb.framework.idempotent.core.aop.IdempotentAspect;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl.ExpressionIdempotentKeyResolver;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl.UserIdempotentKeyResolver;
import com.giaphd.core.smb.framework.idempotent.core.redis.IdempotentRedisDAO;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

@AutoConfiguration(after = SmbRedisAutoConfiguration.class)
public class SmbIdempotentConfiguration {

    @Bean
    public IdempotentAspect idempotentAspect(List<IdempotentKeyResolver> keyResolvers, IdempotentRedisDAO idempotentRedisDAO) {
        return new IdempotentAspect(keyResolvers, idempotentRedisDAO);
    }

    @Bean
    public IdempotentRedisDAO idempotentRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new IdempotentRedisDAO(stringRedisTemplate);
    }

    

    @Bean
    public DefaultIdempotentKeyResolver defaultIdempotentKeyResolver() {
        return new DefaultIdempotentKeyResolver();
    }

    @Bean
    public UserIdempotentKeyResolver userIdempotentKeyResolver() {
        return new UserIdempotentKeyResolver();
    }

    @Bean
    public ExpressionIdempotentKeyResolver expressionIdempotentKeyResolver() {
        return new ExpressionIdempotentKeyResolver();
    }

}

