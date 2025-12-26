package cn.yanqi.controller;

import cn.yanqi.pojo.Product;
import cn.yanqi.service.ProductService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.security.RolesAllowed;
import java.util.List;

/**
 * @Author:
 * @Date: 17:22
 * @Desc: 产品相关操作
 */
@Controller
@RequestMapping("product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 批量删除
     * @param ids
     * @return
     */
    @RequestMapping("selectDelete")
    public String selectDelete(@RequestParam("ids") int[] ids){
        for (int id : ids) {
            //调用之前写过的指定删除方法即可
            this.productService.deleteById(id);
        }
        return "redirect:/product/findAll";
    }

    /**
     * 产品详情
     * @param id
     * @return
     */
    @RequestMapping("findById")
    public String findById(@RequestParam("id") Integer id,Model model){
        //可以调之前写过的方法，修改之前回显的方法（根据id进行查询）
        Product product = this.productService.editById(id);
        model.addAttribute("product",product);
        return "product-show";
    }

    /**
     * 修改产品信息
     * @param product
     * @return
     */
    @RolesAllowed({"ADMIN"})        
    @RequestMapping("edit")
    public String edit(Product product){
        this.productService.edit(product);
        return "redirect:/product/findAll";
    }


    /**
     * 修改之前先根据id进行查询
     * @param id
     * @param model
     * @return
     */
    @RequestMapping("editById")
    public String editById(@RequestParam("id") Integer id,Model model){
       Product product = this.productService.editById(id);
       model.addAttribute("product", product);
       return "product-edit";
    }


    /**
     * 指定删除
     * @param id
     * @return
     */
    @RolesAllowed({"ADMIN"})
    @RequestMapping("deleteById")
    public String deleteById(@RequestParam("id") Integer id){
        productService.deleteById(id);
        return "redirect:/product/findAll";
    }

    /**
     * 新增产品
     * @param product
     * @return
     */
    @RequestMapping("save")
    public String save(Product product){
        this.productService.save(product);
        return "redirect:/product/findAll";
    }

    /**
     * 查询所有产品
     * @param page
     * @param size
     * @param model
     * @return
     */
    @RequestMapping("findAll")
    public String findAll(
            @RequestParam(value = "page",defaultValue = "1") Integer page,
            @RequestParam(value = "size",defaultValue = "5") Integer size,
            Model model){
        List<Product> list =  this.productService.findAll();
        PageHelper.startPage(page,size);
        PageInfo pageInfo = new PageInfo(list);
        model.addAttribute("pageInfo",pageInfo);
        return "product-list";
    }
}
