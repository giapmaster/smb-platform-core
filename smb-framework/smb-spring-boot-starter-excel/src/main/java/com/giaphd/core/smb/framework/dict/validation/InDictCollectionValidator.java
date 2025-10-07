package com.giaphd.core.smb.framework.dict.validation;

import java.util.Collection;
import java.util.List;

import com.giaphd.core.smb.framework.dict.core.DictFrameworkUtils;

import cn.hutool.core.collection.CollUtil;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class InDictCollectionValidator implements ConstraintValidator<InDict, Collection<?>> {

    private String dictType;

    @Override
    public void initialize(InDict annotation) {
        this.dictType = annotation.type();
    }

    @Override
    public boolean isValid(Collection<?> list, ConstraintValidatorContext context) {
        // If empty, do not validate, pass by default
        if (CollUtil.isEmpty(list)) {
            return true;
        }
        // Validate all values
        List<String> dbValues = DictFrameworkUtils.getDictDataValueList(dictType);
        boolean match = list.stream().allMatch(v -> dbValues.stream()
                .anyMatch(dbValue -> dbValue.equalsIgnoreCase(v.toString())));
        if (match) {
            return true;
        }
        // Validation failed, custom error message
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(
                context.getDefaultConstraintMessageTemplate().replaceAll("{value}", dbValues.toString())
        ).addConstraintViolation();
        return false;
    }

}






