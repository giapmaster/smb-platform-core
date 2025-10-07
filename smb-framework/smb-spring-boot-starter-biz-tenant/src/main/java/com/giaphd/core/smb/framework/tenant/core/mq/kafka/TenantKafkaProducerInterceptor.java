package com.giaphd.core.smb.framework.tenant.core.mq.kafka;

import cn.hutool.core.util.ReflectUtil;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import org.apache.kafka.clients.producer.ProducerInterceptor;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.header.Headers;
import org.springframework.messaging.handler.invocation.InvocableHandlerMethod;

import java.util.Map;

import static com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils.HEADER_TENANT_ID;

/**
 * Kafka producer interceptor that propagates tenant headers.
 *
 * 1. Producers attach the current tenant id to the message headers.
 * 2. Consumers restore the tenant id through {@link InvocableHandlerMethod}.
 */
public class TenantKafkaProducerInterceptor implements ProducerInterceptor<Object, Object> {

    @Override
    public ProducerRecord<Object, Object> onSend(ProducerRecord<Object, Object> record) {
        Long tenantId = TenantContextHolder.getTenantId();
        if (tenantId != null) {
            Headers headers = (Headers) ReflectUtil.getFieldValue(record, "headers"); // private field without accessor; use reflection
            headers.add(HEADER_TENANT_ID, tenantId.toString().getBytes());
        }
        return record;
    }

    @Override
    public void onAcknowledgement(RecordMetadata metadata, Exception exception) {
    }

    @Override
    public void close() {
    }

    @Override
    public void configure(Map<String, ?> configs) {
    }

}
