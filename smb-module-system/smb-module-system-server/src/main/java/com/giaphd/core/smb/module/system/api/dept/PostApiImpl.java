package com.giaphd.core.smb.module.system.api.dept;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

import java.util.Collection;
import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.api.dept.dto.PostRespDTO;
import com.giaphd.core.smb.module.system.dal.dataobject.dept.PostDO;
import com.giaphd.core.smb.module.system.service.dept.PostService;

import jakarta.annotation.Resource;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class PostApiImpl implements PostApi {

    @Resource
    private PostService postService;

    @Override
    public CommonResult<Boolean> validPostList(Collection<Long> ids) {
        postService.validatePostList(ids);
        return success(true);
    }

    @Override
    public CommonResult<List<PostRespDTO>> getPostList(Collection<Long> ids) {
        List<PostDO> list = postService.getPostList(ids);
        return success(BeanUtils.toBean(list, PostRespDTO.class));
    }

}
