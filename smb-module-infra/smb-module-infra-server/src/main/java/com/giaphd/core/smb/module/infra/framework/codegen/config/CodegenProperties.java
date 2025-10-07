package com.giaphd.core.smb.module.infra.framework.codegen.config;

import com.giaphd.core.smb.module.infra.enums.codegen.CodegenFrontTypeEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenVOTypeEnum;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Collection;

@ConfigurationProperties(prefix = "smb.codegen")
@Validated
@Data
public class CodegenProperties {

    /**
     * Base package used for generated Java code.
     */
    @NotNull(message = "Java base package cannot be empty")
    private String basePackage;

    /**
     * List of database schemas that participate in code generation.
     */
    @NotEmpty(message = "Database schemas cannot be empty")
    private Collection<String> dbSchemas;

    /**
     * Default front-end technology stack for generated projects.
     * See {@link CodegenFrontTypeEnum#getType()} for available options.
     */
    @NotNull(message = "Front-end type cannot be empty")
    private Integer frontType;

    /**
     * VO (View Object) style used by the generated code.
     * See {@link CodegenVOTypeEnum#getType()} for available options.
     */
    @NotNull(message = "VO type cannot be empty")
    private Integer voType;

    /**
     * Whether batch deletion endpoints should be generated.
     */
    @NotNull(message = "Batch deletion flag cannot be empty")
    private Boolean deleteBatchEnable;

    /**
     * Whether unit test classes should be generated.
     */
    @NotNull(message = "Unit test flag cannot be empty")
    private Boolean unitTestEnable;

}
