package com.giaphd.core.smb.module.system.controller.admin.ip;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.framework.ip.core.Area;
import com.giaphd.core.smb.framework.ip.core.utils.AreaUtils;
import com.giaphd.core.smb.framework.ip.core.utils.IPUtils;
import com.giaphd.core.smb.module.system.controller.admin.ip.vo.AreaNodeRespVO;

import cn.hutool.core.lang.Assert;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Management backend - area")
@RestController
@RequestMapping("/system/area")
@Validated
public class AreaController {

    @GetMapping("/tree")
    @Operation(summary = "getareaTree")
    public CommonResult<List<AreaNodeRespVO>> getAreaTree() {
        Area area = AreaUtils.getArea(Area.ID_CHINA);
        Assert.notNull(area, "Can't get China");
        return success(BeanUtils.toBean(area.getChildren(), AreaNodeRespVO.class));
    }

    @GetMapping("/get-by-ip")
    @Operation(summary = "get IP Correspondingareaname")
    @Parameter(name = "ip", description = "IP", required = true)
    public CommonResult<String> getAreaByIp(@RequestParam("ip") String ip) {
        // getCity
        Area area = IPUtils.getArea(ip);
        if (area == null) {
            return success("unknown");
        }
        // Format return
        return success(AreaUtils.format(area.getId()));
    }

}
