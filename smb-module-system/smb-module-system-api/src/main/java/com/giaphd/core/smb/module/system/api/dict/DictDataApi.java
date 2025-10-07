package com.giaphd.core.smb.module.system.api.dict;

import java.util.Collection;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.giaphd.core.smb.framework.common.biz.system.dict.DictDataCommonApi;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.system.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;

@FeignClient(name = ApiConstants.NAME) // TODO taro:fallbackFactory =
@Tag(name = "RPC Serve - Dictionary data")
public interface DictDataApi extends DictDataCommonApi {

    String PREFIX = ApiConstants.PREFIX + "/dict-data";

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "checkDictionary dataAre they effective")
    @Parameters({
        @Parameter(name = "dictType", description = "Dictionary Type", example = "SEX", required = true),
        @Parameter(name = "descriptions", description = "Dictionary dataArray of values", example = "1,2", required = true)
    })
    CommonResult<Boolean> validateDictDataList(@RequestParam("dictType") String dictType,
                                               @RequestParam("values") Collection<String> values);

}
