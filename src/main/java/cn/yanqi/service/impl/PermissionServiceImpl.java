package cn.yanqi.service.impl;

import cn.yanqi.mapper.PermissionMapper;
import cn.yanqi.pojo.Permission;
import cn.yanqi.service.PermissionService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 11:13
 * @Desc:
 */
@Service
public class PermissionServiceImpl  implements PermissionService {

    @Autowired
    private PermissionMapper permissionMapper;

    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    @Override
    public List<Permission> findAll(Integer page, Integer size) {
        PageHelper.startPage(page,size);
        return this.permissionMapper.findAll();
    }

    /**
     * 新增权限
     * @param permission
     * @return
     */
    @Override
    public void save(Permission permission) {
        this.permissionMapper.save(permission);
    }

    /**
     * 删除权限
     * @param id
     * @return
     */
    @Override
    public void deletePermission(Integer id) {
        this.permissionMapper.deletePermission(id);
    }
}
