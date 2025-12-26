package cn.yanqi.mapper;

import cn.yanqi.pojo.Role;
import cn.yanqi.pojo.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 15:34
 * @Desc:
 */
@Mapper
public interface UserMapper {


    /**
     * 认证-查询用户
     * @param s
     * @return
     */
    UserInfo findUserByUserName(String s);

    /**
     * 查询所有
     * @return
     */
    List<UserInfo> findAll();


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
     * @param roleId
     */
    void addRoleToUser(@Param("userId") Integer userId,@Param("roleId") Integer roleId);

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
