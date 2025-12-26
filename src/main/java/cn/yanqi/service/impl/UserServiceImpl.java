package cn.yanqi.service.impl;

import cn.yanqi.mapper.UserMapper;
import cn.yanqi.pojo.Role;
import cn.yanqi.pojo.UserInfo;
import cn.yanqi.service.UserService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @Author: yanqi
 * @Date: 15:29
 * @Desc:
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 认证-查询用户
     * @param s
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {

        UserInfo userInfo =  this.userMapper.findUserByUserName(s);

        User user = new User(
                userInfo.getUsername(),
                userInfo.getPassword(),
                userInfo.getStatus() == 0 ? false : true,
                true,
                true,
                true,
                getAuthority(userInfo.getRoles()));
        System.out.println("用户："+userInfo.getUsername());
        System.out.println("=======================");
        return user;
    }

    /**
     * 认证-查询用户对应的角色
     * @param roles
     * @return
     */
    private List<SimpleGrantedAuthority> getAuthority(List<Role> roles) {
        List<SimpleGrantedAuthority> list = new ArrayList<>();
        for (Role role : roles) {
            System.out.println("对应角色:"+role.getRoleName());
            list.add(new SimpleGrantedAuthority("ROLE_"+role.getRoleName()));
        }
        return list;
    }

    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    @Override
    public List<UserInfo> findAll(Integer page, Integer size) {
        PageHelper.startPage(page,size);
        return this.userMapper.findAll();
    }

    /**
     * 新增用户
     * @param userInfo
     */
    @Override
    public void save(UserInfo userInfo) {

        //在写入数据库之前对密码进行加密
        String encode = this.passwordEncoder.encode(userInfo.getPassword());

        userInfo.setPassword(encode);

        this.userMapper.save(userInfo);
    }

    /**
     * 用户详情
     * @param id
     */
    @Override
    public UserInfo findById(Integer id) {
       return this.userMapper.findById(id);
    }

    /**
     * 根据用户id进行查询用户
     * @param id
     * @return
     */
    @Override
    public UserInfo findUserById(Integer id) {
        return this.userMapper.findUserById(id);
    }

    /**
     * 查询当前用户哪些角色可以添加
     * @param id
     * @return
     */
    @Override
    public List<Role> findUserByIdAndAllRole(Integer id) {
        return this.userMapper.findUserByIdAndAllRole(id);
    }

    /**
     * 添加角色
     * @param userId
     * @param ids
     * @return
     */
    @Override
    public void addRoleToUser(Integer userId, Integer[] ids) {
        for (Integer roleId : ids) {
            this.userMapper.addRoleToUser(userId,roleId);
        }
    }

    /**
     * 先把用户对应角色表中的关系删除
     * @param id
     */
    @Override
    public void deleteUserRole(Integer id) {
        this.userMapper.deleteUserRole(id);
    }

    /**
     * 删除用户
     * @param id
     */
    @Override
    public void deleteUser(Integer id) {
        this.userMapper.deleteUser(id);
    }
}
