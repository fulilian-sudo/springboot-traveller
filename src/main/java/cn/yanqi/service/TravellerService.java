package cn.yanqi.service;

import cn.yanqi.pojo.Traveller;

import java.util.List;

/**
 * @Author:
 * @Date: 14:17
 * @Desc:
 */
public interface TravellerService {

    /**
     * 查询所有游客
     * @return
     */
    List<Traveller> findAll();

}
