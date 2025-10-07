package com.giaphd.core.smb.gateway.filter.grey;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.gateway.util.EnvUtils;
import com.alibaba.cloud.nacos.balancer.NacosBalancer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.DefaultResponse;
import org.springframework.cloud.client.loadbalancer.EmptyResponse;
import org.springframework.cloud.client.loadbalancer.Request;
import org.springframework.cloud.client.loadbalancer.RequestDataContext;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.cloud.loadbalancer.core.NoopServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Gray release load balancer identical to the original Yudao implementation.
 *
 * It performs two-stage filtering:
 * <ul>
 *   <li>First match the {@code version} header against instance metadata.</li>
 *   <li>Then filter by the environment tag extracted from {@link EnvUtils}.</li>
 * </ul>
 *
 * If no instances match either criterion the filter gracefully falls back to the
 * full instance list before delegating to the Nacos weighted random balancer.
 *
 * All logic is kept untouched apart from the package rename and English comments.
 *
 */
@RequiredArgsConstructor
@Slf4j
public class GrayLoadBalancer implements ReactorServiceInstanceLoadBalancer {

    private static final String VERSION = "version";

    /**
     * Supplier used to fetch candidate instances for the current serviceId.
     */
    private final ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplierProvider;
    /**
     * Service identifier, only used for logging clarity.
     */
    private final String serviceId;

    @Override
    public Mono<Response<ServiceInstance>> choose(Request request) {
        // Extract the incoming headers so we can inspect the requested version/tag.
        HttpHeaders headers = ((RequestDataContext) request.getContext()).getClientRequest().getHeaders();
        ServiceInstanceListSupplier supplier =
                serviceInstanceListSupplierProvider.getIfAvailable(NoopServiceInstanceListSupplier::new);
        return supplier.get(request).next().map(list -> getInstanceResponse(list, headers));
    }

    private Response<ServiceInstance> getInstanceResponse(List<ServiceInstance> instances, HttpHeaders headers) {
        // No instances available for the target service, bail out.
        if (CollUtil.isEmpty(instances)) {
            log.warn("[getInstanceResponse][serviceId({}) has no available instances]", serviceId);
            return new EmptyResponse();
        }

        // Prefer metadata version that matches the client supplied version header.
        String version = headers.getFirst(VERSION);
        List<ServiceInstance> chooseInstances;
        if (StrUtil.isEmpty(version)) {
            chooseInstances = instances;
        } else {
            chooseInstances = CollectionUtils.filterList(instances,
                    instance -> version.equals(instance.getMetadata().get(VERSION)));
            if (CollUtil.isEmpty(chooseInstances)) {
                log.warn("[getInstanceResponse][serviceId({}) no instance matches version({}), fall back to full list]",
                        serviceId, version);
                chooseInstances = instances;
            }
        }

        // Apply environment tag filtering on top of the version selection.
        chooseInstances = filterTagServiceInstances(chooseInstances, headers);

        // Delegate to Nacos' weighted random selection once the candidate list is ready.
        return new DefaultResponse(NacosBalancer.getHostByRandomWeight3(chooseInstances));
    }

    /**
     * Filter instances by the environment tag. Behaviour copied from EnvLoadBalancerClient.
     *
     * @param instances candidate instances
     * @param headers   request headers
     * @return refined candidate list after tag evaluation
     */
    private List<ServiceInstance> filterTagServiceInstances(List<ServiceInstance> instances, HttpHeaders headers) {
        // When no tag is specified prefer instances that do not declare a tag either.
        String tag = EnvUtils.getTag(headers);
        if (StrUtil.isEmpty(tag)) {
            List<ServiceInstance> chooseInstances = CollectionUtils.filterList(instances,
                    instance -> StrUtil.isEmpty(EnvUtils.getTag(instance)));
            if (CollUtil.isEmpty(chooseInstances)) {
                log.warn("[filterTagServiceInstances][serviceId({}) no tag-free instance found, fall back to full list]",
                        serviceId);
                chooseInstances = instances;
            }
            return chooseInstances;
        }

        // Otherwise require the instance tag to match exactly.
        List<ServiceInstance> chooseInstances = CollectionUtils.filterList(instances,
                instance -> tag.equals(EnvUtils.getTag(instance)));
        if (CollUtil.isEmpty(chooseInstances)) {
            log.warn("[filterTagServiceInstances][serviceId({}) no instance matches tag({}), fall back to full list]",
                    serviceId, tag);
            chooseInstances = instances;
        }
        return chooseInstances;
    }

}

