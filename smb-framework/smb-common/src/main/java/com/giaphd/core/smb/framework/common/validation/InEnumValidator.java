package com.giaphd.core.smb.framework.common.validation;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class InEnumValidator implements ConstraintValidator<InEnum, Object> {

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
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        // Allow null values; use @NotNull / @NotEmpty when required.
        if (value == null) {
            return true;
        }
        // Accept values that are part of the enum.
        if (values.contains(value)) {
            return true;
        }
        // Replace the default message so {value} resolves to the allowed list.
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate()
                .replace("{value}", values.toString())).addConstraintViolation();
        return false;
    }

}

