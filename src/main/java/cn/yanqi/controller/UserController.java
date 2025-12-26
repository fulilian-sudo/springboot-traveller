package cn.yanqi.controller;

import cn.yanqi.pojo.Product;
import cn.yanqi.pojo.Role;
import cn.yanqi.pojo.UserInfo;
import cn.yanqi.service.UserService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 10:31
 * @Desc:
 */
@Controller
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 删除用户
     * @param id
     * @return
     */
    @RequestMapping("deleteUser")
    public String deleteUser(@RequestParam Integer id){
        //先把用户对应角色表中的关系删除
        this.userService.deleteUserRole(id);
        //删除用户
        this.userService.deleteUser(id);

        return "redirect:/user/findAll";
    }

    /**
     * 添加角色
     * @param userId
     * @param ids
     * @return
     */
    @RequestMapping("addRoleToUser")
    public String addRoleToUser(@RequestParam Integer userId, @RequestParam Integer[] ids){
        this.userService.addRoleToUser(userId,ids);
        return "redirect:/user/findAll";
    }

    /**
     * 先查询当前用户哪些角色可以添加
     * @param id
     * @param model
     * @return
     */
    @RequestMapping("findUserByIdAndAllRole")
    public String findUserByIdAndAllRole(@RequestParam Integer id, Model model){

        //下次给用户添加角色，得知道给哪个用户进行添加角色
        UserInfo userInfo = this.userService.findUserById(id);
        model.addAttribute("user", userInfo);

        //先查询当前用户哪些角色可以添加
        List<Role> roleList =  this.userService.findUserByIdAndAllRole(id);
        model.addAttribute("roleList", roleList);

        return "user-role-add";
    }

    /**
     * 用户详情
     * @param id
     * @return
     */
    @RequestMapping("findById")
    public String findById(@RequestParam Integer id, Model model){
        UserInfo userInfo =  this.userService.findById(id);
        model.addAttribute("user", userInfo);
        return "user-show";
    }


    /**
     * 新增用户
     * @param userInfo
     * @return
     */
    @RequestMapping("save")
    public String save(UserInfo userInfo){
        this.userService.save(userInfo);
        return "redirect:/user/findAll";
    }

    /**
     * 查询所有
     * @param page
     * @param size
     * @param model
     * @return
     */
    @RequestMapping("findAll")
    public String findAll(@RequestParam(value = "page",defaultValue = "1") Integer page ,
                          @RequestParam(value = "size",defaultValue = "5") Integer size,
                          Model model){
        List<UserInfo> list =  this.userService.findAll(page,size);

        PageInfo pageInfo = new PageInfo(list);


        model.addAttribute("pageInfo",pageInfo);

        return "user-list";
    }

    /**
     * 获取登录的用户名
     * @return
     */
    @RequestMapping("getUsername")
    @ResponseBody
    public String getUsername(){
       User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user.getUsername();
    }
}
