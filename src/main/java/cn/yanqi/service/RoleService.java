package cn.yanqi.service;

import cn.yanqi.pojo.Permission;
import cn.yanqi.pojo.Role;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 9:22
 * @Desc:
 */
public interface RoleService {

    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    List<Role> findAll(Integer page, Integer size);

    /**
     * 新增角色
     * @param role
     * @return
     */
    void save(Role role);

    /**
     * 查询详情
     * @param id
     * @return
     */
    Role findById(Integer id);

    /**
     * 添加权限之前查询哪些权限可以添加
     * @param id
     * @return
     */
    List<Permission> findRoleByIdAndAllPermission(Integer id);

    /**
     * 添加角色
     * @param roleId
     * @param ids
     * @return
     */
    void addPermissionToRole(Integer roleId, Integer[] ids);


    /**
     * 删除角色
     * @param id
     */
    void deleteRoleById(Integer id);
}
