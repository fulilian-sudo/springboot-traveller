package cn.yanqi.service.impl;

import cn.yanqi.mapper.RoleMapper;
import cn.yanqi.pojo.Permission;
import cn.yanqi.pojo.Role;
import cn.yanqi.service.RoleService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 9:23
 * @Desc:
 */
@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    @Override
    public List<Role> findAll(Integer page, Integer size) {
        PageHelper.startPage(page,size);
        return this.roleMapper.findAll();
    }

    /**
     * 新增角色
     * @param role
     * @return
     */
    @Override
    public void save(Role role) {
        this.roleMapper.save(role);
    }

    /**
     * 查询详情
     * @param id
     * @return
     */
    @Override
    public Role findById(Integer id) {
        return this.roleMapper.findById(id);
    }

    /**
     * 添加权限之前查询哪些权限可以添加
     * @param id
     * @return
     */
    @Override
    public List<Permission> findRoleByIdAndAllPermission(Integer id) {
        return this.roleMapper.findRoleByIdAndAllPermission(id);
    }


    /**
     * 添加角色
     * @param roleId
     * @param ids
     * @return
     */
    @Override
    public void addPermissionToRole(Integer roleId, Integer[] ids) {
        for (Integer pid : ids) {
            this.roleMapper.addPermissionToRole(roleId,pid);
        }
    }

    /**
     * 删除角色
     * @param id
     */
    @Override
    public void deleteRoleById(Integer id) {
        //删除角色-从users_role表解关系
        this.roleMapper.deleteFrom_users_role_ById(id);
        //删除角色-从role_permission表解关系
        this.roleMapper.deleteFrom_role_permission_ById(id);
        //删除角色-从role表删除
        this.roleMapper.deleteRoleById(id);
    }
}
