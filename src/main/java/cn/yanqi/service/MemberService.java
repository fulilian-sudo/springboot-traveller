package cn.yanqi.service;

import cn.yanqi.pojo.Member;

import java.util.List;

/**
 * @Author:
 * @Date: 14:12
 * @Desc:
 */
public interface MemberService {

    /**
     * 查询所有会员
     * @return
     */
    List<Member> findAll();

}
