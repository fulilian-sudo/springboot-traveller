package cn.yanqi.mapper;

import cn.yanqi.pojo.Product;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author:
 * @Date: 17:33
 * @Desc:
 */
@Repository
public interface ProductMapper {

    /**
     * 查询所有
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
