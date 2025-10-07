package com.giaphd.core.smb.framework.common.validation;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.util.validation.ValidationUtils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MobileValidator implements ConstraintValidator<Mobile, String> {

    @Override
    public void initialize(Mobile annotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Allow blank values; use @NotBlank when presence is required.
        if (StrUtil.isEmpty(value)) {
            return true;
        }
        // Delegate to the shared mobile-phone checker.
        return ValidationUtils.isMobile(value);
    }

}

