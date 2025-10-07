package com.giaphd.core.smb.module.system.framework.operatelog.core;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.dal.dataobject.dept.PostDO;
import com.giaphd.core.smb.module.system.service.dept.PostService;
import com.mzt.logapi.service.IParseFunction;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Job name {@link IParseFunction} Implementation Class
 *
 * @author HUIHUI
 */
@Slf4j
@Component
public class PostParseFunction implements IParseFunction {

    public static final String NAME = "getPostById";

    @Resource
    private PostService postService;

    @Override
    public String functionName() {
        return NAME;
    }

    @Override
    public String apply(Object value) {
        if (StrUtil.isEmptyIfStr(value)) {
            return "";
        }

        // Get job information
        PostDO post = postService.getPost(Convert.toLong(value));
        if (post == null) {
            log.warn("[apply][Obtain a job{{}}Empty", value);
            return "";
        }
        return post.getName();
    }

}
