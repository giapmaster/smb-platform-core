package com.giaphd.core.smb.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.enums.permission.MenuTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * menu DO
 *
 * @author ruoyi
 */
@TableName("system_menu")
@KeySequence("system_menu_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@TenantIgnore
public class MenuDO extends BaseDO {

    /**
     * menuserial number - Root node
     */
    public static final Long ID_ROOT = 0L;

    /**
     * menuserial number
     */
    @TableId
    private Long id;
    /**
     * menuname
     */
    private String name;
    /**
     * Permission ID
     *
     * The general format is:${system}:${Module}:${operate}
     * For example:system:admin:add,Right now system Adding an administrator for the service。
     *
     * When we put it MenuDO After being given to a character, it means that the character has the resource:
     * - For the backend, @PreAuthorize Annotation, configuration API The interface requires this permission, so that API Interface permission control。
     * - For the front end，With front-end tags，Configure whether the button is displayed，Avoid when the user does not have this permission，resultCanbylookarriveShouldoperate。
     */
    private String permission;
    /**
     * menutype
     *
     * enumerate {@link MenuTypeEnum}
     */
    private Integer type;
    /**
     * Display order
     */
    private Integer sort;
    /**
     * fathermenuID
     */
    private Long parentId;
    /**
     * Routing address
     *
     * if path for http(s) when it is an external link
     */
    private String path;
    /**
     * menupictureStandard
     */
    private String icon;
    /**
     * Component path
     */
    private String component;
    /**
     * Component name
     */
    private String componentName;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Is it visible
     *
     * Onlyhavemenu、Directory usage
     * whenset upSetfor true hour，ShouldmenuNomeetingexhibitionShowexistsidesidecolumn，But the route still exists。For example, some independent editing pages /edit/1024 etc.
     */
    private Boolean visible;
    /**
     * Whether to cache
     *
     * Onlyhavemenu、Directory usage，No Vue Routed keep-alive characteristic
     * Notice：ifopenstartcache，It must be filled in {@link #componentName} Properties, otherwise it cannot be cached
     */
    private Boolean keepAlive;
    /**
     * Whether it always displays
     *
     * iffor false hour，whenShouldmenuOnlyhaveoneindivualsonmenuhour，Don't show yourself，straightcatchexhibitionShowsonmenu
     */
    private Boolean alwaysShow;

}
