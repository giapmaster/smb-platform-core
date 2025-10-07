package com.giaphd.core.smb.framework.desensitize.core.base.handler;

import cn.hutool.core.util.ReflectUtil;

import java.lang.annotation.Annotation;

/** Desensitization Handler. */
public interface DesensitizationHandler<T extends Annotation> {

    /** desensitize method. */
    String desensitize(String origin, T annotation);

    /** get Disable method. */
    default String getDisable(T annotation) {
        
        try {
            return (String) ReflectUtil.invoke(annotation, "disable");
        } catch (Exception ex) {
            return "";
        }
    }

}




