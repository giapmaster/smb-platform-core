package com.giaphd.core.smb.module.system.framework.rpc.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

import com.giaphd.core.smb.module.infra.api.config.ConfigApi;
import com.giaphd.core.smb.module.infra.api.file.FileApi;
import com.giaphd.core.smb.module.infra.api.websocket.WebSocketSenderApi;

@Configuration(value = "systemRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {FileApi.class, WebSocketSenderApi.class, ConfigApi.class})
public class RpcConfiguration {
}
