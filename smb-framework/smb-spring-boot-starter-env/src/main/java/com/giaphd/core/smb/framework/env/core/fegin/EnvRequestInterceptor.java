package com.giaphd.core.smb.framework.env.core.fegin;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.env.core.context.EnvContextHolder;
import com.giaphd.core.smb.framework.env.core.util.EnvUtils;
import feign.RequestInterceptor;
import feign.RequestTemplate;

/**
 * Feign interceptor that forwards the environment tag.
 */
public class EnvRequestInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        String tag = EnvContextHolder.getTag();
        if (StrUtil.isNotEmpty(tag)) {
            EnvUtils.setTag(requestTemplate, tag);
        }
    }

}
