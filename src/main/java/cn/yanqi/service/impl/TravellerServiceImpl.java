package cn.yanqi.service.impl;

import cn.yanqi.mapper.TravellerMapper;
import cn.yanqi.pojo.Traveller;
import cn.yanqi.service.TravellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:
 * @Date: 14:17
 * @Desc:
 */
@Service
public class TravellerServiceImpl implements TravellerService {


    @Autowired
    private TravellerMapper travellerMapper;

    /**
     * 查询所有游客
     * @return
     */
    @Override
    public List<Traveller> findAll() {
        return this.travellerMapper.findAll();
    }
}
