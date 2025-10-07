package com.giaphd.core.smb.framework.common.validation;

import cn.hutool.core.collection.CollUtil;
import com.giaphd.core.smb.framework.common.core.ArrayValuable;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class InEnumCollectionValidator implements ConstraintValidator<InEnum, Collection<?>> {

    private List<?> values;

    @Override
    public void initialize(InEnum annotation) {
        ArrayValuable<?>[] values = annotation.value().getEnumConstants();
        if (values.length == 0) {
            this.values = Collections.emptyList();
        } else {
            this.values = Arrays.asList(values[0].array());
        }
    }

    @Override
    public boolean isValid(Collection<?> list, ConstraintValidatorContext context) {
        if (list == null) {
            return true;
        }
        // Ensure every element belongs to the enum value set.
        if (CollUtil.containsAll(values, list)) {
            return true;
        }
        // Replace the default message so {value} resolves to the offending collection.
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate()
                .replace("{value}", CollUtil.join(list, ","))).addConstraintViolation();
        return false;
    }

}

