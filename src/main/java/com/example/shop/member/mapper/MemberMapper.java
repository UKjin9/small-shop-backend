package com.example.shop.member.mapper;

import com.example.shop.member.domain.Member;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface MemberMapper {
    Member findByLoginId( String loginId);

    int insert(Member member);
}
