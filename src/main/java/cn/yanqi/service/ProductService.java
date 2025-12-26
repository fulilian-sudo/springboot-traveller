package cn.yanqi.service;

import cn.yanqi.pojo.Product;

import java.util.List;

/**
 * @Author:
 * @Date: 17:22
 * @Desc:
 */
public interface ProductService {
    /**
     * 查询所有
     * @param page
     * @param size
     * @return
     */
    List<Product> findAll();

    /**
     * 新增产品
     * @param product
     * @return
     */
    void save(Product product);

    /**
     * 指定删除
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 修改之前先根据id进行查询
     * @param id
     * @return
     */
    Product editById(Integer id);

    /**
     * 修改产品信息
     * @param product
     * @return
     */
    void edit(Product product);
}
