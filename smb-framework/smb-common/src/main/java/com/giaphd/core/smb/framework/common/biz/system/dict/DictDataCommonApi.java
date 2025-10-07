package com.giaphd.core.smb.framework.common.biz.system.dict;

import com.giaphd.core.smb.framework.common.biz.system.dict.dto.DictDataRespDTO;
import com.giaphd.core.smb.framework.common.enums.RpcConstants;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = RpcConstants.SYSTEM_NAME, primary = false)
@Tag(name = "RPC – Dictionary data")
public interface DictDataCommonApi {

    String PREFIX = RpcConstants.SYSTEM_PREFIX + "/dict-data";

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "Fetch dictionary data by type")
    @Parameter(name = "dictType", description = "Dictionary type", example = "SEX", required = true)
    CommonResult<List<DictDataRespDTO>> getDictDataList(@RequestParam("dictType") String dictType);

}

