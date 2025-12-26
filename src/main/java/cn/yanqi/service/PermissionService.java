package cn.yanqi.service;

import cn.yanqi.pojo.Permission;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 11:13
 * @Desc:
 */
public interface PermissionService {
    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    List<Permission> findAll(Integer page, Integer size);

    /**
     * 新增权限
     * @param permission
     * @return
     */
    void save(Permission permission);

    /**
     * 删除权限
     * @param id
     * @return
     */
    void deletePermission(Integer id);
}
