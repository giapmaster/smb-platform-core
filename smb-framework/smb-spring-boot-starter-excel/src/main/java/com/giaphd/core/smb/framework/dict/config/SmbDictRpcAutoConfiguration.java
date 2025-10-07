package com.giaphd.core.smb.framework.dict.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

import com.giaphd.core.smb.framework.common.biz.system.dict.DictDataCommonApi;

/**
 * Auto configuration for remote dictionary RPC
 *
 */
@AutoConfiguration
@EnableFeignClients(clients = DictDataCommonApi.class) 
public class SmbDictRpcAutoConfiguration {
}






