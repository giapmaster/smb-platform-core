/**
* When the Nacos configuration changes, the built-in listener in Spring Cloud Alibaba Nacos Config will detect the configuration refresh, ultimately triggering a refresh of the Gateway's routing information.
*
* See the "6. Implementing Dynamic Routing with Nacos Configuration Center" section of the blog post https://www.iocoder.cn/Spring-Cloud/Spring-Cloud-Gateway/
*
* Usage: In Nacos, modify the DataId to match the configuration in gateway-server.yaml and modify the spring.cloud.gateway.routes configuration item.
*/
package com.giaphd.core.smb.gateway.route.dynamic;
