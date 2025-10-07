package com.giaphd.core.smb.framework.apilog.config;

import com.giaphd.core.smb.framework.common.biz.infra.logger.ApiAccessLogCommonApi;
import com.giaphd.core.smb.framework.common.biz.infra.logger.ApiErrorLogCommonApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/** No description provided. */
@AutoConfiguration
@EnableFeignClients(clients = {ApiAccessLogCommonApi.class, ApiErrorLogCommonApi.class}) 
public class SmbApiLogRpcAutoConfiguration {
}





