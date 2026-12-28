package com.example.shop.member.dto.res;

import com.example.shop.member.domain.MemberRole;
import lombok.Builder;
import lombok.Getter;

@Getter
//좀더 가독성과 원하는 정보만을 보내기 위해 builder를 사용
@Builder
public class LoginResult {
    private final long memberId;
    private final String loginId;
    private final MemberRole role;
}
