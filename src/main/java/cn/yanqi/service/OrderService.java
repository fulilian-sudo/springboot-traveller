package cn.yanqi.service;

import cn.yanqi.pojo.Orders;

import java.util.List;

/**
 * @Author:
 * @Date: 16:53
 * @Desc:
 */
public interface OrderService {
    /**
     * 查询所有订单
     * @param page
     * @param size
     * @return
     */
    List<Orders> findAll(Integer page, Integer size);

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    Orders findById(Integer id);


    /**
     * 新增订单
     * @param orders
     * @return
     */
    void save(Orders orders);

    /**
     * 订单orderNum查询订单id
     * @param orderNum
     * @return
     */
    Integer finByOrdersNum(String orderNum);

    /**
     * 在中间表order_traveller 添加  订单id  旅客id
     * @param orderId
     * @param travellerId
     */
    void addOrderAndTraveller(Integer orderId, List<Integer> travellerId);


    /**
     * 先根据id查询订单信息
     * @param id
     * @return
     */
    Orders editById(Integer id);

    /**
     * 根据订单id 获取与订单相关联的游客id
     * @param id
     * @return
     */
    List<Integer> getSelectTravlellerIdsByOrderId(Integer id);

    /**
     *根据订单id  修改 order表信息
     * @param orders
     */
    void editOrder(Orders orders);

    /**
     * 根据订单id  删除order_traveller中间表 订单和游客 之间关系
     * @param id
     */
    void delectOrderTravellerById(Integer id);

    /**
     * 根据订单id 删除订单信息
     * @param id
     */
    void deleteOrderById(Integer id);
}
