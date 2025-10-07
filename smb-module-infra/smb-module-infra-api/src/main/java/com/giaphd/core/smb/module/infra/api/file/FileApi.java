package com.giaphd.core.smb.module.infra.api.file;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.infra.api.file.dto.FileCreateReqDTO;
import com.giaphd.core.smb.module.infra.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

@FeignClient(name = ApiConstants.NAME) // TODO: fallbackFactory =
@Tag(name = "RPC Service - File")
public interface FileApi {

    String PREFIX = ApiConstants.PREFIX + "/file";

    /**
     * Save a file and return the access path
     *
     * @param content file content
     * @return file path
     */
    default String createFile(byte[] content) {
        return createFile(content, null, null, null);
    }

    /**
     * Save a file and return the access path
     *
     * @param content file content
     * @param name file name, optional
     * @return file path
     */
    default String createFile(byte[] content, String name) {
        return createFile(content, name, null, null);
    }

    /**
     * Save a file and return the access path
     *
     * @param content file content
     * @param name file name, optional
     * @param directory directory, optional
     * @param type MIME type of the file, optional
     * @return file path
     */
    default String createFile(@NotEmpty(message = "File content must not be empty") byte[] content,
                              String name, String directory, String type) {
        return createFile(new FileCreateReqDTO().setName(name).setDirectory(directory).setType(type).setContent(content)).getCheckedData();
    }

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "Save a file and return the access path")
    CommonResult<String> createFile(@Valid @RequestBody FileCreateReqDTO createReqDTO);

    /**
     * Generate a presigned URL for reading a file
     *
     * @param url the full file access URL
     * @param expirationSeconds expiration in seconds
     * @return presigned URL
     */
    @GetMapping(PREFIX + "/presigned-url")
    @Operation(summary = "Generate a presigned URL for reading a file")
    CommonResult<String> presignGetUrl(@NotEmpty(message = "URL must not be empty") @RequestParam("url") String url,
                                       Integer expirationSeconds);

}
