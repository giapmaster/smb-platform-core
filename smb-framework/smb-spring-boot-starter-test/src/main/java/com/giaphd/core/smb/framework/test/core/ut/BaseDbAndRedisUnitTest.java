package com.giaphd.core.smb.framework.test.core.ut;

import cn.hutool.extra.spring.SpringUtil;
import com.giaphd.core.smb.framework.datasource.config.SmbDataSourceAutoConfiguration;
import com.giaphd.core.smb.framework.mybatis.config.SmbMybatisAutoConfiguration;
import com.giaphd.core.smb.framework.redis.config.SmbRedisAutoConfiguration;
import com.giaphd.core.smb.framework.test.config.RedisTestConfiguration;
import com.giaphd.core.smb.framework.test.config.SqlInitializationTestConfiguration;
import com.alibaba.druid.spring.boot3.autoconfigure.DruidDataSourceAutoConfigure;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import org.redisson.spring.starter.RedissonAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

/** No description provided. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, classes = BaseDbAndRedisUnitTest.Application.class)
@ActiveProfiles("unit-test") 
@Sql(scripts = "/sql/clean.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) 
public class BaseDbAndRedisUnitTest {

    @Import({
            
            SmbDataSourceAutoConfiguration.class, 
            DataSourceAutoConfiguration.class, 
            DataSourceTransactionManagerAutoConfiguration.class, 
            DruidDataSourceAutoConfigure.class, 
            SqlInitializationTestConfiguration.class, 
            
            SmbMybatisAutoConfiguration.class, 
            MybatisPlusAutoConfiguration.class, 

            
            RedisTestConfiguration.class, 
            SmbRedisAutoConfiguration.class, 
            RedisAutoConfiguration.class, 
            RedissonAutoConfiguration.class, 

            
            SpringUtil.class
    })
    public static class Application {
    }

}







