package com.giaphd.core.smb.framework.env.core.fegin;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.framework.env.core.context.EnvContextHolder;
import com.giaphd.core.smb.framework.env.core.util.EnvUtils;
import com.alibaba.cloud.nacos.balancer.NacosBalancer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.DefaultResponse;
import org.springframework.cloud.client.loadbalancer.EmptyResponse;
import org.springframework.cloud.client.loadbalancer.Request;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.cloud.client.loadbalancer.reactive.ReactiveLoadBalancer;
import org.springframework.cloud.loadbalancer.core.NoopServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Load balancer that prefers instances matching the current environment tag.
 */
@RequiredArgsConstructor
@Slf4j
public class EnvLoadBalancerClient implements ReactorServiceInstanceLoadBalancer {

    /**
     * Supplies service instances for the target service.
     */
    private final ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplierProvider;
    /**
     * Name of the service being resolved (used for logging only).
     */
    private final String serviceId;
    /**
     * Delegate load balancer.
     */
    private final ReactiveLoadBalancer<ServiceInstance> reactiveLoadBalancer;

    @Override
    public Mono<Response<ServiceInstance>> choose(Request request) {
        ServiceInstanceListSupplier supplier = serviceInstanceListSupplierProvider.getIfAvailable(NoopServiceInstanceListSupplier::new);
        return supplier.get(request).next().map(list -> {
            // No tag provided: filter out tagged instances to avoid hitting test environments from local calls.
            String tag = EnvContextHolder.getTag();
            if (StrUtil.isEmpty(tag)) {
                return getInstanceResponseWithoutTag(list);
            }

            // Tag present: pick instances that match it.
            return getInstanceResponse(list, tag);
        });
    }

    private Response<ServiceInstance> getInstanceResponse(List<ServiceInstance> instances, String tag) {
        // Bail out when nothing is registered.
        if (CollUtil.isEmpty(instances)) {
            log.warn("[getInstanceResponse][serviceId({}) instance list is empty]", serviceId);
            return new EmptyResponse();
        }

        // Filter to instances with the desired tag.
        List<ServiceInstance> chooseInstances = CollectionUtils.filterList(instances, instance -> tag.equals(EnvUtils.getTag(instance)));
        if (CollUtil.isEmpty(chooseInstances)) {
            log.warn("[getInstanceResponse][serviceId({}) has no instances matching tag({}), falling back to all instances]", serviceId, tag);
            chooseInstances = instances;
        }

        // Random weighted selection courtesy of Nacos (replace when using another registry).
        // TODO: mirror https://juejin.cn/post/7056770721858469896 for same-subnet handling
        return new DefaultResponse(NacosBalancer.getHostByRandomWeight3(chooseInstances));
    }

    /**
     * When no tag is provided, prefer instances without a tag.
     */
    private Response<ServiceInstance> getInstanceResponseWithoutTag(List<ServiceInstance> instances) {
        if (CollUtil.isEmpty(instances)) {
            log.warn("[getInstanceResponseWithoutTag][serviceId({}) instance list is empty]", serviceId);
            return new EmptyResponse();
        }

        List<ServiceInstance> chooseInstances = CollectionUtils.filterList(instances, instance -> StrUtil.isEmpty(EnvUtils.getTag(instance)));
        // If none match, allow tagged instances as a fallback.
        if (CollUtil.isEmpty(chooseInstances)) {
            chooseInstances = instances;
        }

        // TODO: mirror https://juejin.cn/post/7056770721858469896 for same-subnet handling
        return new DefaultResponse(NacosBalancer.getHostByRandomWeight3(chooseInstances));
    }

}
