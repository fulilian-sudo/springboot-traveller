package cn.yanqi.controller;

import cn.yanqi.pojo.Permission;
import cn.yanqi.pojo.Product;
import cn.yanqi.service.PermissionService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @Author: yanqi
 * @Date: 11:11
 * @Desc:
 */
@Controller
@RequestMapping("permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 删除权限
     * @param id
     * @return
     */
    @RequestMapping("deletePermission")
    public String deletePermission(@RequestParam Integer id){
        this.permissionService.deletePermission(id);
        return "redirect:/permission/findAll";
    }

    /**
     * 新增权限
     * @param permission
     * @return
     */
    @RequestMapping("save")
    public String save(Permission permission){
        this.permissionService.save(permission);
        return "redirect:/permission/findAll";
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

        List<Permission> list =  this.permissionService.findAll(page,size);

        PageInfo pageInfo = new PageInfo(list);

        model.addAttribute("pageInfo",pageInfo);

        return "permission-list";
    }
}
