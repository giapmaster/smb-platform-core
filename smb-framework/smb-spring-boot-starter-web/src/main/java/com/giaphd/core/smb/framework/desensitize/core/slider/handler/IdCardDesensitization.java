package com.giaphd.core.smb.framework.desensitize.core.slider.handler;

import com.giaphd.core.smb.framework.desensitize.core.slider.annotation.IdCardDesensitize;

/** Id Card Desensitization. */
public class IdCardDesensitization extends AbstractSliderDesensitizationHandler<IdCardDesensitize> {
    @Override
    Integer getPrefixKeep(IdCardDesensitize annotation) {
        return annotation.prefixKeep();
    }

    @Override
    Integer getSuffixKeep(IdCardDesensitize annotation) {
        return annotation.suffixKeep();
    }

    @Override
    String getReplacer(IdCardDesensitize annotation) {
        return annotation.replacer();
    }

}




