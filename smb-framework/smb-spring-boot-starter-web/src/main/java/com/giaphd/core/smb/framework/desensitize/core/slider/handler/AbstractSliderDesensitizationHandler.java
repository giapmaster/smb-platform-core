package com.giaphd.core.smb.framework.desensitize.core.slider.handler;

import com.giaphd.core.smb.framework.common.util.spring.SpringExpressionUtils;
import com.giaphd.core.smb.framework.desensitize.core.base.handler.DesensitizationHandler;

import java.lang.annotation.Annotation;

/** No description provided. */
public abstract class AbstractSliderDesensitizationHandler<T extends Annotation>
        implements DesensitizationHandler<T> {

    @Override
    public String desensitize(String origin, T annotation) {
        
        Object disable = SpringExpressionUtils.parseExpression(getDisable(annotation));
        if (Boolean.TRUE.equals(disable)) {
            return origin;
        }

        
        int prefixKeep = getPrefixKeep(annotation);
        int suffixKeep = getSuffixKeep(annotation);
        String replacer = getReplacer(annotation);
        int length = origin.length();
        int interval = length - prefixKeep - suffixKeep;

        
        if (interval <= 0) {
            return buildReplacerByLength(replacer, length);
        }

        
        return origin.substring(0, prefixKeep) +
                buildReplacerByLength(replacer, interval) +
                origin.substring(prefixKeep + interval);
    }

    /** build Replacer By Length method. */
    private String buildReplacerByLength(String replacer, int length) {
        return replacer.repeat(length);
    }

    /** get Prefix Keep method. */
    abstract Integer getPrefixKeep(T annotation);

    /** get Suffix Keep method. */
    abstract Integer getSuffixKeep(T annotation);

    /** get Replacer method. */
    abstract String getReplacer(T annotation);

}




