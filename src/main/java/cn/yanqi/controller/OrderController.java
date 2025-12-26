package cn.yanqi.controller;

import cn.yanqi.pojo.Member;
import cn.yanqi.pojo.Orders;
import cn.yanqi.pojo.Product;
import cn.yanqi.pojo.Traveller;
import cn.yanqi.service.MemberService;
import cn.yanqi.service.OrderService;
import cn.yanqi.service.ProductService;
import cn.yanqi.service.TravellerService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.templateparser.raw.IRawHandler;

import javax.annotation.security.RolesAllowed;
import java.util.List;

/**
 * @Author:
 * @Date: 16:53
 * @Desc:
 */
@Controller
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private TravellerService travellerService;

    /**
     * 指定删除订单
     * @param id
     * @return
     */
    @RequestMapping("deleteById")
    public String deleteById(@RequestParam("id") Integer id){
        //先解除订单与游客关系，删除order_traveller （调用之前修改订单中的解除关系的方法）
        this.orderService.delectOrderTravellerById(id);

        //根据订单id 删除orders数据 delete from orders where id = #{id}
        this.orderService.deleteOrderById(id);

        return "redirect:/order/findAll";
    }

    /**
     * 修改订单
     * @param orders
     * @return
     */
    @RequestMapping("editOrder")
    public String editOrder(Orders orders){
        //根据订单id  修改 order表信息
        this.orderService.editOrder(orders);

        //根据订单id  删除order_traveller中间表 订单和游客 之间关系
        this.orderService.delectOrderTravellerById(orders.getId());

        //重新添加 order_traveller中间表 订单和游客 (在新增订单里已经写过了)
        this.orderService.addOrderAndTraveller(orders.getId(),orders.getTravellerId());

        return "redirect:/order/findAll";
    }


    /**
     * 修改订单-回显
     * @param id
     * @return
     */
    @RequestMapping("editById")
    public String editById(@RequestParam("id") Integer id, Model model){
        //先根据订单id 查询订单
        Orders orders = this.orderService.editById(id);

        //查询产品，之前写
        List<Product> productList = this.productService.findAll();
        //查询会员，之前写
        List<Member> memberList = this.memberService.findAll();
        //查询游客，之前写
        List<Traveller> travellerList = this.travellerService.findAll();

        //根据订单id 获取与订单相关联的游客id
        List<Integer>  travllerIds =  this.orderService.getSelectTravlellerIdsByOrderId(id);

        model.addAttribute("order", orders);
        model.addAttribute("productList",productList );
        model.addAttribute("memberList", memberList);
        model.addAttribute("travellerList",travellerList );
        model.addAttribute("selectedTravellerIds", travllerIds);

        return "order-edit";
    }


    /**
     * 新增订单
     * @param orders
     * @return
     */
    @RolesAllowed({"ADMIN"})
    @RequestMapping("save")
    public String save(Orders orders){

        //添加订单 orders product mebmber 三张表的信息
        this.orderService.save(orders);

        //根据添加订单orderNum查询订单id  select id from orders where orderNum = #{orderNum}
        Integer orderId = this.orderService.finByOrdersNum(orders.getOrderNum());

        //在中间表order_traveller 添加  订单id  旅客id
        this.orderService.addOrderAndTraveller(orderId,orders.getTravellerId());

        return "redirect:/order/findAll";
    }

    /**
     * 新增定单，同时查询出有哪些product ,member,traveller
     * @return
     */
    @RequestMapping("add")
    public String add(Model model){
        //下拉查询 product , 在产品模块中实现过了，直接调用
        List<Product> productList = this.productService.findAll();
        //下拉查询 member
        List<Member> memberList =  this.memberService.findAll();
        //下拉查询  traveller
        List<Traveller> travellerList =  this.travellerService.findAll();

        model.addAttribute("productList", productList);
        model.addAttribute("memberList", memberList);
        model.addAttribute("travellerList", travellerList);

        return "order-add";
    }

    /**
     * 查询订单详情
     * @param id
     * @param model
     * @return
     */
    @RequestMapping("findById")
    public String findById(@RequestParam("id") Integer id, Model model){
        Orders orders = this.orderService.findById(id);
        model.addAttribute("order",orders);
        return "order-show";
    }

    /**
     * 查询订单
     */
    @RequestMapping("findAll")
    public String findAll(@RequestParam(value = "page",defaultValue = "1") Integer page,
                          @RequestParam(value = "size",defaultValue = "5") Integer size, Model model){
        List<Orders> orders = this.orderService.findAll(page,size);

        PageInfo pageInfo = new PageInfo(orders);
        model.addAttribute("pageInfo", pageInfo);
        return "order-list";
    }
}
