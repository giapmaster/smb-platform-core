package com.giaphd.core.smb.framework.dict.validation;

import java.util.List;

import com.giaphd.core.smb.framework.dict.core.DictFrameworkUtils;

import cn.hutool.core.util.StrUtil;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class InDictValidator implements ConstraintValidator<InDict, Object> {

    private String dictType;

    @Override
    public void initialize(InDict annotation) {
        this.dictType = annotation.type();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        // If null, do not validate, pass by default
        if (value == null) {
            return true;
        }
        // Validate value
        final List<String> values = DictFrameworkUtils.getDictDataValueList(dictType);
        boolean match = values.stream().anyMatch(v -> StrUtil.equalsIgnoreCase(v, value.toString()));
        if (match) {
            return true;
        }
        // Validation failed, custom error message
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(
                context.getDefaultConstraintMessageTemplate().replaceAll("{value}", values.toString())
        ).addConstraintViolation();
        return false;
    }

}






