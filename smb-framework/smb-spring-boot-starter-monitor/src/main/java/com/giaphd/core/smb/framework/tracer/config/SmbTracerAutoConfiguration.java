package com.giaphd.core.smb.framework.tracer.config;

import com.giaphd.core.smb.framework.common.enums.WebFilterOrderEnum;
import com.giaphd.core.smb.framework.tracer.core.filter.TraceFilter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

/**
 * Auto-configuration that enables tracing when the SkyWalking toolkit is available.
 */
@AutoConfiguration
@ConditionalOnClass(name = {
        "org.apache.skywalking.apm.toolkit.opentracing.SkywalkingTracer", // Provided by apm-toolkit-opentracing.jar
//        "io.opentracing.Tracer", // Provided by opentracing-api.jar
        "jakarta.servlet.Filter"
})
@EnableConfigurationProperties(TracerProperties.class)
@ConditionalOnProperty(prefix = "smb.tracer", value = "enable", matchIfMissing = true)
public class SmbTracerAutoConfiguration {

    // TODO:  SkyWalking does not support the latest opentracing release, and opentracing itself is sunset.
    // Switch to OpenTelemetry once the migration path is ready.
//    @Bean
//    public BizTraceAspect bizTracingAop() {
//        return new BizTraceAspect(tracer());
//    }
//
//    @Bean
//    public Tracer tracer() {
//        // Create the SkyWalking tracer
//        SkywalkingTracer tracer = new SkywalkingTracer();
//        // Register it as the GlobalTracer instance
//        GlobalTracer.registerIfAbsent(tracer);
//        return tracer;
//    }

    /**
     * Register {@link TraceFilter} so each HTTP response carries the current trace id.
     */
    @Bean
    public FilterRegistrationBean<TraceFilter> traceFilter() {
        FilterRegistrationBean<TraceFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new TraceFilter());
        registrationBean.setOrder(WebFilterOrderEnum.TRACE_FILTER);
        return registrationBean;
    }

}

