package com.giaphd.core.smb.framework.signature.config;

import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import com.giaphd.core.smb.framework.signature.core.aop.ApiSignatureAspect;
import com.giaphd.core.smb.framework.signature.core.redis.ApiSignatureRedisDAO;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

/** No description provided. */
@AutoConfiguration(after = SmbRedisAutoConfiguration.class)
public class SmbApiSignatureAutoConfiguration {

    @Bean
    public ApiSignatureAspect signatureAspect(ApiSignatureRedisDAO signatureRedisDAO) {
        return new ApiSignatureAspect(signatureRedisDAO);
    }

    @Bean
    public ApiSignatureRedisDAO signatureRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new ApiSignatureRedisDAO(stringRedisTemplate);
    }

}







