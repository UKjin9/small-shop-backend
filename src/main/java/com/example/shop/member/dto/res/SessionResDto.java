package com.example.shop.member.dto.res;

import com.example.shop.member.domain.MemberRole;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class SessionResDto {
    private final String loginId;
    private final MemberRole role;

    public static SessionResDto from(LoginResult user) {
        return new SessionResDto(user.getLoginId(), user.getRole());
    }
}
