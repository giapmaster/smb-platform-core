package com.giaphd.core.smb.framework.desensitize.core.regex.handler;

import com.giaphd.core.smb.framework.desensitize.core.regex.annotation.EmailDesensitize;

/** Email Desensitization Handler. */
public class EmailDesensitizationHandler extends AbstractRegexDesensitizationHandler<EmailDesensitize> {

    @Override
    String getRegex(EmailDesensitize annotation) {
        return annotation.regex();
    }

    @Override
    String getReplacer(EmailDesensitize annotation) {
        return annotation.replacer();
    }

}




