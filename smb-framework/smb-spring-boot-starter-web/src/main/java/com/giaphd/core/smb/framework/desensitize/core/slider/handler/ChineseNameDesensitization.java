package com.giaphd.core.smb.framework.desensitize.core.slider.handler;

import com.giaphd.core.smb.framework.desensitize.core.slider.annotation.ChineseNameDesensitize;

/** Chinese Name Desensitization. */
public class ChineseNameDesensitization extends AbstractSliderDesensitizationHandler<ChineseNameDesensitize> {

    @Override
    Integer getPrefixKeep(ChineseNameDesensitize annotation) {
        return annotation.prefixKeep();
    }

    @Override
    Integer getSuffixKeep(ChineseNameDesensitize annotation) {
        return annotation.suffixKeep();
    }

    @Override
    String getReplacer(ChineseNameDesensitize annotation) {
        return annotation.replacer();
    }

}




