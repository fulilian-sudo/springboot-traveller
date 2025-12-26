package cn.yanqi.mapper;

import cn.yanqi.pojo.Permission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 11:14
 * @Desc:
 */
@Mapper
public interface PermissionMapper {

    /**
     * 查询所有
     * @return
     */
    List<Permission> findAll();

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
