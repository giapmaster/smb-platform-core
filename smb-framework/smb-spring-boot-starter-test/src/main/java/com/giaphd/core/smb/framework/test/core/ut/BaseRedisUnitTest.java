package com.giaphd.core.smb.framework.test.core.ut;

import cn.hutool.extra.spring.SpringUtil;
import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import com.giaphd.core.smb.framework.test.config.RedisTestConfiguration;
import org.redisson.spring.starter.RedissonAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

/** No description provided. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, classes = BaseRedisUnitTest.Application.class)
@ActiveProfiles("unit-test") 
public class BaseRedisUnitTest {

    @Import({
            
            RedisTestConfiguration.class, 
            RedisAutoConfiguration.class, 
            SmbRedisAutoConfiguration.class, 
            RedissonAutoConfiguration.class, 

            
            SpringUtil.class
    })
    public static class Application {
    }

}





