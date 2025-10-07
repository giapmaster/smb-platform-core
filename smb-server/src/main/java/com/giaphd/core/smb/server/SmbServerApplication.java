package com.giaphd.core.smb.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目的启动类
 *
 *
 * @author 芋道源码
 */
@SuppressWarnings("SpringComponentScan") // Ignore IDEA does not recognize ${smb.info.base-package}
@SpringBootApplication(scanBasePackages = {"${smb.info.base-package}.server", "${smb.info.base-package}.module"},
        excludeName = {
            // RPC 
//            "org.springframework.cloud.openfeign.FeignAutoConfiguration",
//            "com.giaphd.core.smb..module.system.framework.rpc.config.RpcConfiguration"
        })
public class SmbServerApplication {

    public static void main(String[] args) {

        SpringApplication.run(SmbServerApplication .class, args);
//        new SpringApplicationBuilder(SmbServerApplication .class)
//                .applicationStartup(new BufferingApplicationStartup(20480))
//                .run(args);

    }

}
