package cn.yanqi.controller;

import cn.yanqi.pojo.Permission;
import cn.yanqi.pojo.Role;
import cn.yanqi.pojo.UserInfo;
import cn.yanqi.service.RoleService;
import com.github.pagehelper.PageInfo;
import javafx.css.StyleOrigin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 9:20
 * @Desc:
 */
@Controller
@RequestMapping("role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 删除角色
     * @param id
     * @return
     */
    @RequestMapping("deleteRole")
    public String deleteRole(@RequestParam Integer id){

        //删除角色-role表删除
        this.roleService.deleteRoleById(id);

        return "redirect:/role/findAll";
    }

    /**
     * 添加角色
     * @param roleId
     * @param ids
     * @return
     */
    @RequestMapping("addPermissionToRole")
    public String addPermissionToRole(@RequestParam Integer roleId, @RequestParam Integer[] ids ){
        this.roleService.addPermissionToRole(roleId,ids);
        return "redirect:/role/findAll";
    }


    /**
     * 添加权限之前查询哪些权限可以添加
     * @param id
     * @return
     */
    @RequestMapping("findRoleByIdAndAllPermission")
    public String findRoleByIdAndAllPermission(@RequestParam Integer id ,Model model){

        //再提交得知道给哪个角色添加权限,调用查询详情方法
        Role roleId = this.roleService.findById(id);
        model.addAttribute("role", roleId);

        //添加权限之前查询哪些权限可以添加
        List<Permission> permissionList =  this.roleService.findRoleByIdAndAllPermission(id);
        model.addAttribute("permissionList",permissionList);
        return "role-permission-add";
    }

    /**
     * 查询详情
     * @param id
     * @param model
     * @return
     */
    @RequestMapping("findById")
    public String findById(@RequestParam Integer id, Model model){
       Role role =  this.roleService.findById(id);
       model.addAttribute("role",role);
       return "role-show";
    }

    /**
     * 新增角色
     * @param role
     * @return
     */
    @RequestMapping("save")
    public String save(Role role){
        this.roleService.save(role);
        return "redirect:/role/findAll";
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
        List<Role> list =  this.roleService.findAll(page,size);

        PageInfo pageInfo = new PageInfo(list);

        model.addAttribute("pageInfo",pageInfo);

        return "role-list";
    }
}
