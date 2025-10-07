package com.giaphd.core.smb.framework.desensitize.core.slider.handler;

import com.giaphd.core.smb.framework.desensitize.core.slider.annotation.FixedPhoneDesensitize;

/** Fixed Phone Desensitization. */
public class FixedPhoneDesensitization extends AbstractSliderDesensitizationHandler<FixedPhoneDesensitize> {

    @Override
    Integer getPrefixKeep(FixedPhoneDesensitize annotation) {
        return annotation.prefixKeep();
    }

    @Override
    Integer getSuffixKeep(FixedPhoneDesensitize annotation) {
        return annotation.suffixKeep();
    }

    @Override
    String getReplacer(FixedPhoneDesensitize annotation) {
        return annotation.replacer();
    }

}




