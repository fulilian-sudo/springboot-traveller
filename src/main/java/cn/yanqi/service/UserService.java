package cn.yanqi.service;

import cn.yanqi.pojo.Role;
import cn.yanqi.pojo.UserInfo;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 15:28
 * @Desc:
 */
public interface UserService extends UserDetailsService {

    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    List<UserInfo> findAll(Integer page, Integer size);

    /**
     * 新增用户
     * @param userInfo
     */
    void save(UserInfo userInfo);

    /**
     * 用户详情
     * @param id
     */
    UserInfo findById(Integer id);

    /**
     * 根据用户id进行查询用户
     * @param id
     * @return
     */
    UserInfo findUserById(Integer id);

    /**
     * 查询当前用户哪些角色可以添加
     * @param id
     * @return
     */
    List<Role> findUserByIdAndAllRole(Integer id);

    /**
     * 添加角色
     * @param userId
     * @param ids
     * @return
     */
    void addRoleToUser(Integer userId, Integer[] ids);

    /**
     * 先把用户对应角色表中的关系删除
     * @param id
     */
    void deleteUserRole(Integer id);

    /**
     * 删除用户
     * @param id
     */
    void deleteUser(Integer id);
}
