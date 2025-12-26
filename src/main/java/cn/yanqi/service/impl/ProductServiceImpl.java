package cn.yanqi.service.impl;

import cn.yanqi.mapper.OrderMapper;
import cn.yanqi.mapper.ProductMapper;
import cn.yanqi.pojo.Product;
import cn.yanqi.service.ProductService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:
 * @Date: 17:23
 * @Desc:
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private OrderMapper orderMapper;

    /**
     * 查询所有
     * @return
     */
    @Override
    public List<Product> findAll() {

        return this.productMapper.findAll();
    }

    /**
     * 新增产品
     * @param product
     * @return
     */
    @Override
    public void save(Product product) {
        this.productMapper.save(product);
    }

    /**
     * 指定删除
     * @param id
     */
    @Override
    public void deleteById(Integer id) {
        //如果这个产品线路有引用，无法进行删除（产品线路删除，你的定单还有这个产品线路引用）
        //在删除产品之前把order表中的productId取消掉
        this.orderMapper.updateById(id);

        //指定删除产品线路
        this.productMapper.deleteById(id);
    }

    /**
     * 修改之前先根据id进行查询
     * @param id
     * @return
     */
    @Override
    public Product editById(Integer id) {
        return this.productMapper.editById(id);
    }

    /**
     * 修改产品信息
     * @param product
     * @return
     */
    @Override
    public void edit(Product product) {
        this.productMapper.edit(product);
    }
}
