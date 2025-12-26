package cn.yanqi.mapper;

import cn.yanqi.pojo.Member;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author:
 * @Date: 14:14
 * @Desc:
 */
@Repository
public interface MemberMapper {

    /**
     * 查询所有会员
     * @return
     */
    List<Member> findAll();

}
