package com.giaphd.core.smb.framework.operatelog.config;

import com.giaphd.core.smb.framework.common.biz.system.logger.OperateLogCommonApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/** No description provided. */
@AutoConfiguration
@EnableFeignClients(clients = {OperateLogCommonApi.class}) 
public class SmbOperateLogRpcAutoConfiguration {
}






