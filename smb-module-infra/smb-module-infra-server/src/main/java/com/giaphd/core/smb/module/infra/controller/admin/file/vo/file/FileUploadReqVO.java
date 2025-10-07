package com.giaphd.core.smb.module.infra.controller.admin.file.vo.file;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Schema(description = "Management backend - Upload file Request VO")
@Data
public class FileUploadReqVO {

    @Schema(description = "File attachment", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "File attachmentCan't be empty")
    private MultipartFile file;

    @Schema(description = "File Directory", example = "XXX/YYY")
    private String directory;

    @AssertTrue(message = "File DirectoryIncorrect")
    @JsonIgnore
    public boolean isDirectoryValid() {
        return !StrUtil.containsAny(directory, "..", "/", "\\");
    }

}
