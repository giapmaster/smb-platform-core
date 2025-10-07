package com.giaphd.core.smb.module.system.convert.auth;

import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertSet;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.filterList;
import static com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO.ID_ROOT;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.slf4j.LoggerFactory;

import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeSendReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeUseReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialUserBindReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthLoginRespVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthPermissionInfoRespVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsLoginReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsSendReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSocialLoginReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;
import com.giaphd.core.smb.module.system.enums.permission.MenuTypeEnum;

import cn.hutool.core.collection.CollUtil;

@Mapper
public interface AuthConvert {

    AuthConvert INSTANCE = Mappers.getMapper(AuthConvert.class);

    AuthLoginRespVO convert(OAuth2AccessTokenDO bean);

    default AuthPermissionInfoRespVO convert(AdminUserDO user, List<RoleDO> roleList, List<MenuDO> menuList) {
        return AuthPermissionInfoRespVO.builder()
                .user(BeanUtils.toBean(user, AuthPermissionInfoRespVO.UserVO.class))
                .roles(convertSet(roleList, RoleDO::getCode))
                // Permission identification information
                .permissions(convertSet(menuList, MenuDO::getPermission))
                // Menu Tree
                .menus(buildMenuTree(menuList))
                .build();
    }

    AuthPermissionInfoRespVO.MenuVO convertTreeNode(MenuDO menu);

    /**
     * WillMenu List，BuildbecomeMenu Tree
     *
     * @param menuList Menu List
     * @return Menu Tree
     */
    default List<AuthPermissionInfoRespVO.MenuVO> buildMenuTree(List<MenuDO> menuList) {
        if (CollUtil.isEmpty(menuList)) {
            return Collections.emptyList();
        }
        // Remove button
        menuList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // Sort to ensure the orderliness of the menu
        menuList.sort(Comparator.comparing(MenuDO::getSort));

        // BuildMenu Tree
        // use LinkedHashMap The reason is to sort 。It can be used in fact Stream API It's just too ugly。
        Map<Long, AuthPermissionInfoRespVO.MenuVO> treeNodeMap = new LinkedHashMap<>();
        menuList.forEach(menu -> treeNodeMap.put(menu.getId(), AuthConvert.INSTANCE.convertTreeNode(menu)));
        // Handling father-son relationship
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(ID_ROOT)).forEach(childNode -> {
            // Obtain the parent node
            AuthPermissionInfoRespVO.MenuVO parentNode = treeNodeMap.get(childNode.getParentId());
            if (parentNode == null) {
                LoggerFactory.getLogger(getClass()).error("[buildRouterTree][resource({}) Parent resource not found({})]",
                        childNode.getId(), childNode.getParentId());
                return;
            }
            // Add yourself to the parent node
            if (parentNode.getChildren() == null) {
                parentNode.setChildren(new ArrayList<>());
            }
            parentNode.getChildren().add(childNode);
        });
        // Obtain all root nodes
        return filterList(treeNodeMap.values(), node -> ID_ROOT.equals(node.getParentId()));
    }

    SocialUserBindReqDTO convert(Long userId, Integer userType, AuthSocialLoginReqVO reqVO);

    SmsCodeSendReqDTO convert(AuthSmsSendReqVO reqVO);

    SmsCodeUseReqDTO convert(AuthSmsLoginReqVO reqVO, Integer scene, String usedIp);

}
