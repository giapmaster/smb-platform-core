package com.giaphd.core.smb.framework.desensitize.core.slider.handler;

import com.giaphd.core.smb.framework.desensitize.core.slider.annotation.MobileDesensitize;

/** Mobile Desensitization. */
public class MobileDesensitization extends AbstractSliderDesensitizationHandler<MobileDesensitize> {

    @Override
    Integer getPrefixKeep(MobileDesensitize annotation) {
        return annotation.prefixKeep();
    }

    @Override
    Integer getSuffixKeep(MobileDesensitize annotation) {
        return annotation.suffixKeep();
    }

    @Override
    String getReplacer(MobileDesensitize annotation) {
        return annotation.replacer();
    }

}




