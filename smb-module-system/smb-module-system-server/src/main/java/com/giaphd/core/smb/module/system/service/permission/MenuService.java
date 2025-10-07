package com.giaphd.core.smb.module.system.service.permission;

import java.util.Collection;
import java.util.List;

import com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu.MenuListReqVO;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu.MenuSaveVO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;

/**
 * menu Service interface
 *
 * @author Taro path source code
 */
public interface MenuService {

    /**
     * createmenu
     *
     * @param createReqVO menuinformation
     * @return createoutComeofmenuserial number
     */
    Long createMenu(MenuSaveVO createReqVO);

    /**
     * renewmenu
     *
     * @param updateReqVO menuinformation
     */
    void updateMenu(MenuSaveVO updateReqVO);

    /**
     * deletemenu
     *
     * @param id menuserial number
     */
    void deleteMenu(Long id);

    /**
     * Batch Deletemenu
     *
     * @param ids menuserial numberArray
     */
    void deleteMenuList(List<Long> ids);

    /**
     * getPlacehavemenuList
     *
     * @return menuList
     */
    List<MenuDO> getMenuList();

    /**
     * Based on tenant，screenselectmenuList
     * Notice，If it is a system tenant，returnofreturnyesCompletemenu
     *
     * @param reqVO Filter criteria request VO
     * @return menuList
     */
    List<MenuDO> getMenuListByTenant(MenuListReqVO reqVO);

    /**
     * Filter outclosecloseofmenuandThatsonmenu
     *
     * @param list menuList
     * @return PassfilterbackofmenuList
     */
    List<MenuDO> filterDisableMenus(List<MenuDO> list);

    /**
     * screenselectmenuList
     *
     * @param reqVO Filter criteria request VO
     * @return menuList
     */
    List<MenuDO> getMenuList(MenuListReqVO reqVO);

    /**
     * getPermissionsCorrespondingmenuserial numberArray
     *
     * @param permission Permission ID
     * @return Array
     */
    List<Long> getMenuIdListByPermissionFromCache(String permission);

    /**
     * getmenu
     *
     * @param id menuserial number
     * @return menu
     */
    MenuDO getMenu(Long id);

    /**
     * getmenuArray
     *
     * @param ids menuserial numberArray
     * @return menuArray
     */
    List<MenuDO> getMenuList(Collection<Long> ids);

}
