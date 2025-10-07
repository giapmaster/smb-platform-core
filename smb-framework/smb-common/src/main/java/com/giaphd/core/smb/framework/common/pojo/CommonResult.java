package com.giaphd.core.smb.framework.common.pojo;

import cn.hutool.core.lang.Assert;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.giaphd.core.smb.framework.common.exception.ErrorCode;
import com.giaphd.core.smb.framework.common.exception.ServiceException;
import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil;
import lombok.Data;

import java.io.Serializable;
import java.util.Objects;

/**
 * Generic RPC response wrapper used by all services.
 */
@Data
public class CommonResult<T> implements Serializable {

    /** Business error code. */
    private Integer code;
    /** Associated error message. */
    private String msg;
    /** Payload returned by the service. */
    private T data;

    /**
     * Build a new error result by copying another instance.
     */
    public static <T> CommonResult<T> error(CommonResult<?> result) {
        return error(result.getCode(), result.getMsg());
    }

    public static <T> CommonResult<T> error(Integer code, String message) {
        Assert.notEquals(GlobalErrorCodeConstants.SUCCESS.getCode(), code, "error code must not be SUCCESS");
        CommonResult<T> result = new CommonResult<>();
        result.code = code;
        result.msg = message;
        return result;
    }

    public static <T> CommonResult<T> error(ErrorCode errorCode, Object... params) {
        Assert.notEquals(GlobalErrorCodeConstants.SUCCESS.getCode(), errorCode.getCode(), "error code must not be SUCCESS");
        CommonResult<T> result = new CommonResult<>();
        result.code = errorCode.getCode();
        result.msg = ServiceExceptionUtil.doFormat(errorCode.getCode(), errorCode.getMsg(), params);
        return result;
    }

    public static <T> CommonResult<T> error(ErrorCode errorCode) {
        return error(errorCode.getCode(), errorCode.getMsg());
    }

    public static <T> CommonResult<T> success(T data) {
        CommonResult<T> result = new CommonResult<>();
        result.code = GlobalErrorCodeConstants.SUCCESS.getCode();
        result.data = data;
        result.msg = "";
        return result;
    }

    public static boolean isSuccess(Integer code) {
        return Objects.equals(code, GlobalErrorCodeConstants.SUCCESS.getCode());
    }

    @JsonIgnore
    public boolean isSuccess() {
        return isSuccess(code);
    }

    @JsonIgnore
    public boolean isError() {
        return !isSuccess();
    }

    /**
     * Throw a {@link ServiceException} if the result represents an error.
     */
    public void checkError() throws ServiceException {
        if (isSuccess()) {
            return;
        }
        throw new ServiceException(code, msg);
    }

    /**
     * Return the payload after verifying the result was successful.
     */
    @JsonIgnore
    public T getCheckedData() {
        checkError();
        return data;
    }

    public static <T> CommonResult<T> error(ServiceException serviceException) {
        return error(serviceException.getCode(), serviceException.getMessage());
    }

}

