package com.giaphd.core.smb.module.system.controller.admin.notify;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;
import static com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.apilog.core.annotation.ApiAccessLog;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.message.NotifyMessageMyPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.message.NotifyMessagePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.message.NotifyMessageRespVO;
import com.giaphd.core.smb.module.system.dal.dataobject.notify.NotifyMessageDO;
import com.giaphd.core.smb.module.system.service.notify.NotifyMessageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;

@Tag(name = "Management backend - My website message")
@RestController
@RequestMapping("/system/notify-message")
@Validated
public class NotifyMessageController {

    @Resource
    private NotifyMessageService notifyMessageService;

    // ========== Manage all website messages ==========

    @GetMapping("/get")
    @Operation(summary = "Obtain a message on the site")
    @Parameter(name = "id", description = "serial number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notify-message:query')")
    public CommonResult<NotifyMessageRespVO> getNotifyMessage(@RequestParam("id") Long id) {
        NotifyMessageDO message = notifyMessageService.getNotifyMessage(id);
        return success(BeanUtils.toBean(message, NotifyMessageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "Obtain a message on the sitePagination")
    @PreAuthorize("@ss.hasPermission('system:notify-message:query')")
    public CommonResult<PageResult<NotifyMessageRespVO>> getNotifyMessagePage(@Valid NotifyMessagePageReqVO pageVO) {
        PageResult<NotifyMessageDO> pageResult = notifyMessageService.getNotifyMessagePage(pageVO);
        return success(BeanUtils.toBean(pageResult, NotifyMessageRespVO.class));
    }

    // ========== Check your own website message ==========

    @GetMapping("/my-page")
    @Operation(summary = "getMy website messagePagination")
    public CommonResult<PageResult<NotifyMessageRespVO>> getMyMyNotifyMessagePage(@Valid NotifyMessageMyPageReqVO pageVO) {
        PageResult<NotifyMessageDO> pageResult = notifyMessageService.getMyMyNotifyMessagePage(pageVO,
                getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(BeanUtils.toBean(pageResult, NotifyMessageRespVO.class));
    }

    @PutMapping("/update-read")
    @Operation(summary = "Mark the website letter as read")
    @Parameter(name = "ids", description = "serial numberList", required = true, example = "1024,2048")
    public CommonResult<Boolean> updateNotifyMessageRead(@RequestParam("ids") List<Long> ids) {
        notifyMessageService.updateNotifyMessageRead(ids, getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(Boolean.TRUE);
    }

    @PutMapping("/update-all-read")
    @Operation(summary = "Mark all website messages as read")
    public CommonResult<Boolean> updateAllNotifyMessageRead() {
        notifyMessageService.updateAllNotifyMessageRead(getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(Boolean.TRUE);
    }

    @GetMapping("/get-unread-list")
    @Operation(summary = "Get the latest website message list of the current user, default 10 strip")
    @Parameter(name = "size", description = "10")
    public CommonResult<List<NotifyMessageRespVO>> getUnreadNotifyMessageList(
            @RequestParam(name = "size", defaultValue = "10") Integer size) {
        List<NotifyMessageDO> list = notifyMessageService.getUnreadNotifyMessageList(
                getLoginUserId(), UserTypeEnum.ADMIN.getValue(), size);
        return success(BeanUtils.toBean(list, NotifyMessageRespVO.class));
    }

    @GetMapping("/get-unread-count")
    @Operation(summary = "Obtain the number of unread messages in the site of the current user")
    @ApiAccessLog(enable = false) // Since the front-end will constantly poll the interface, it is meaningless to record the log
    public CommonResult<Long> getUnreadNotifyMessageCount() {
        return success(notifyMessageService.getUnreadNotifyMessageCount(
                getLoginUserId(), UserTypeEnum.ADMIN.getValue()));
    }

}
