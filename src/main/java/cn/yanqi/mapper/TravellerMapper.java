package cn.yanqi.mapper;

import cn.yanqi.pojo.Traveller;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author:
 * @Date: 14:19
 * @Desc:
 */
@Repository
public interface TravellerMapper {
    /**
     * 查询所有游客
     * @return
     */
    List<Traveller> findAll();
}
