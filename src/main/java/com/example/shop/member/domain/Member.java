package com.example.shop.member.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
public class Member {
    // 가입 시에는 아직 번호가 없고, 저장된 회원을 조회하면 DB가 발급한 번호가 들어온다.
    private final Long memberId;

    @NonNull
    private final String loginId;

    @NonNull
    private final String passwordHash;

    @NonNull
    private final String name;

    @NonNull
    private final String email;

    @NonNull
    private final MemberRole role;
}
