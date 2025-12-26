package cn.yanqi.mapper;

import cn.yanqi.pojo.Permission;
import cn.yanqi.pojo.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 9:24
 * @Desc:
 */
@Mapper
public interface RoleMapper {

    /**
     * 查询所有
     * @return
     */
    List<Role> findAll();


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
     * @param pid
     */
    void addPermissionToRole(@Param("roleId") Integer roleId,@Param("pid") Integer pid);

    /**
     * 删除角色-从users_role表解关系
     * @param id
     */
    void deleteFrom_users_role_ById(Integer id);

    /**
     * 删除角色-从role_permission表解关系
     * @param id
     */
    void deleteFrom_role_permission_ById(Integer id);

    /**
     * 删除角色-从role表删除
     * @param id
     */
    void deleteRoleById(Integer id);

}
