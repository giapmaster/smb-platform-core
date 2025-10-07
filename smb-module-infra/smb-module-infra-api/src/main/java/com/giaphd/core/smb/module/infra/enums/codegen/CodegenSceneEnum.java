package com.giaphd.core.smb.module.infra.enums.codegen;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * Enum of code generation scenes
 *
 * @author Taro path source code
 */
@AllArgsConstructor
@Getter
public enum CodegenSceneEnum {

    ADMIN(1, "Admin Console", "admin", ""),
    APP(2, "User App", "app", "App");

    /**
     * Scene id
     */
    private final Integer scene;
    /**
     * Scene name
     */
    private final String name;
    /**
     * Base package name
     */
    private final String basePackage;
    /**
     * Prefix for Controller and VO classes
     */
    private final String prefixClass;

    public static CodegenSceneEnum valueOf(Integer scene) {
        return firstMatch(sceneEnum -> sceneEnum.getScene().equals(scene), values());
    }

}
