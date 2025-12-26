package cn.yanqi.service.impl;

import cn.yanqi.mapper.OrderMapper;
import cn.yanqi.pojo.Orders;
import cn.yanqi.service.OrderService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:
 * @Date: 16:53
 * @Desc:
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    /**
     * 查询所有订单
     * @param page
     * @param size
     * @return
     */
    @Override
    public List<Orders> findAll(Integer page, Integer size) {
        PageHelper.startPage(page,size);
        return this.orderMapper.findAll();
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    @Override
    public Orders findById(Integer id) {
        return this.orderMapper.findById(id);
    }

    /**
     * 新增订单
     * @param orders
     * @return
     */
    @Override
    public void save(Orders orders) {
        this.orderMapper.save(orders);
    }

    /**
     * 订单orderNum查询订单id
     * @param orderNum
     * @return
     */
    @Override
    public Integer finByOrdersNum(String orderNum) {
        return this.orderMapper.finByOrdersNum(orderNum);
    }

    /**
     * 在中间表order_traveller 添加  订单id  旅客id
     * @param orderId
     * @param travellerId
     */
    @Override
    public void addOrderAndTraveller(Integer orderId, List<Integer> travellerId) {
        this.orderMapper.addOrderAndTraveller(orderId,travellerId);
    }

    /**
     * 先根据id查询订单信息
     * @param id
     * @return
     */
    @Override
    public Orders editById(Integer id) {
        return this.orderMapper.editById(id);
    }

    /**
     * 根据订单id 获取与订单相关联的游客id
     * @param id
     * @return
     */
    @Override
    public List<Integer> getSelectTravlellerIdsByOrderId(Integer id) {
        return this.orderMapper.getSelectTravlellerIdsByOrderId(id);
    }

    /**
     *根据订单id  修改 order表信息
     * @param orders
     */
    @Override
    public void editOrder(Orders orders) {
        this.orderMapper.editOrder(orders);
    }

    /**
     * 根据订单id  删除order_traveller中间表 订单和游客 之间关系
     * @param id
     */
    @Override
    public void delectOrderTravellerById(Integer id) {
        this.orderMapper.delectOrderTravellerById(id);
    }

    /**
     * 根据订单id 删除订单信息
     * @param id
     */
    @Override
    public void deleteOrderById(Integer id) {
        this.orderMapper.deleteOrderById(id);
    }


}
