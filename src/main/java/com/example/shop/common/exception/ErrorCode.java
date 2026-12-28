package com.example.shop.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_LOGIN(HttpStatus.UNAUTHORIZED, "아이디와 비밀번호를 확인해 주세요."),
    DUPLICATE_MEMBER(HttpStatus.CONFLICT, "이미 사용 중인 아이디 또는 이메일입니다."),
    PASSWORD_TOO_LONG(HttpStatus.BAD_REQUEST, "비밀번호는 72바이트 이내로 입력해 주세요.");

    private final HttpStatus status;
    private final String message;
}
