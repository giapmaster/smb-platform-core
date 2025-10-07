package com.giaphd.core.smb.module.system.job.demo;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.framework.tenant.core.job.TenantJob;
import com.xxl.job.core.handler.annotation.XxlJob;

@Component
public class DemoJob {

    @XxlJob("demoJob")
    @TenantJob
    public void execute() {
        System.out.println("Delightful");
    }

}
