package com.giaphd.core.smb.gateway.util;

import cn.hutool.core.thread.ThreadUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * After the project starts successfully, print documentation-related addresses
 *
 */
@Component
@Slf4j
public class BannerApplicationRunner implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) {
        ThreadUtil.execute(() -> {
            ThreadUtil.sleep(1, TimeUnit.SECONDS); // Delay 1 second to ensure output completes
            log.info("\n----------------------------------------------------------\n\t" +
                            "Project launch successful！\n\t" +
                            "----------------------------------------------------------");

            // Data reports
            // System.out.println("[Report module smb-module-report tutorial][see https://cloud.iocoder.cn/report/ to enable]");
            // Workflow
            // System.out.println("[Workflow module smb-module-bpm tutorial][see https://cloud.iocoder.cn/bpm/ to enable]");
            // Mall system
            // System.out.println("[Mall system smb-module-mall tutorial][see https://cloud.iocoder.cn/mall/build/ to enable]");
            // ERP system
            // System.out.println("[ERP system smb-module-erp tutorial][see https://cloud.iocoder.cn/erp/build/ to enable]");
            // CRM system
            // System.out.println("[CRM system smb-module-crm tutorial][see https://cloud.iocoder.cn/crm/build/ to enable]");
            // WeChat Official Account
            // System.out.println("[WeChat Official Account smb-module-mp tutorial][see https://cloud.iocoder.cn/mp/build/ to enable]");
            // Payment platform
            // System.out.println("[Payment system smb-module-pay tutorial][see https://doc.iocoder.cn/pay/build/ to enable]");
            // AI large model
            // System.out.println("[AI large model smb-module-ai tutorial][see https://cloud.iocoder.cn/ai/build/ to enable]");
            // IoT
            // System.out.println("[IoT smb-module-iot tutorial][see https://doc.iocoder.cn/iot/build/ to enable]");
        });
    }

}
