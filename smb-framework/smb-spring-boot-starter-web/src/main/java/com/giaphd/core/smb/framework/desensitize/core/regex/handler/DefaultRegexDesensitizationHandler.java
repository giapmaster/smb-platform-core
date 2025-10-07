package com.giaphd.core.smb.framework.desensitize.core.regex.handler;

import com.giaphd.core.smb.framework.desensitize.core.regex.annotation.RegexDesensitize;

/** Default Regex Desensitization Handler. */
public class DefaultRegexDesensitizationHandler extends AbstractRegexDesensitizationHandler<RegexDesensitize> {

    @Override
    String getRegex(RegexDesensitize annotation) {
        return annotation.regex();
    }

    @Override
    String getReplacer(RegexDesensitize annotation) {
        return annotation.replacer();
    }

    @Override
    public String getDisable(RegexDesensitize annotation) {
        return annotation.disable();
    }

}




