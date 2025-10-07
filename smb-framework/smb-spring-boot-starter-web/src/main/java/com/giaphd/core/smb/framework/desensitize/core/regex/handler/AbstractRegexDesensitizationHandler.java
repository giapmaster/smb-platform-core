package com.giaphd.core.smb.framework.desensitize.core.regex.handler;

import com.giaphd.core.smb.framework.common.util.spring.SpringExpressionUtils;
import com.giaphd.core.smb.framework.desensitize.core.base.handler.DesensitizationHandler;

import java.lang.annotation.Annotation;

/** No description provided. */
public abstract class AbstractRegexDesensitizationHandler<T extends Annotation>
        implements DesensitizationHandler<T> {

    @Override
    public String desensitize(String origin, T annotation) {
        
        Object disable = SpringExpressionUtils.parseExpression(getDisable(annotation));
        if (Boolean.TRUE.equals(disable)) {
            return origin;
        }

        
        String regex = getRegex(annotation);
        String replacer = getReplacer(annotation);
        return origin.replaceAll(regex, replacer);
    }

    /** get Regex method. */
    abstract String getRegex(T annotation);

    /** get Replacer method. */
    abstract String getReplacer(T annotation);

}




