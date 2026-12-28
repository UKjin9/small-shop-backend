package com.example.shop.member.service;

import com.example.shop.common.exception.BusinessException;
import com.example.shop.common.exception.ErrorCode;
import com.example.shop.member.domain.Member;
import com.example.shop.member.dto.req.LoginReqDto;
import com.example.shop.member.dto.req.SignupReqDto;
import com.example.shop.member.dto.res.LoginResult;
import com.example.shop.member.mapper.MemberMapper;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {
    private static final int BCRYPT_MAX_BYTES = 72;

    private final MemberMapper mapper;
    private final PasswordEncoder encoder;

    public LoginResult login(LoginReqDto loginReqDto) {
        //사용이 많은 값을 변수로 처리
        String loginId = loginReqDto.getLoginId().strip();
        String password = loginReqDto.getPassword();

        // BCrypt 입력 한도를 넘으면 회원 조회 전에 거절한다.
        // 조회전 확인해서 쓸데없는 조회를 없앰
        if (exceedsBcryptLimit(password)) {
            throw new BusinessException(ErrorCode.INVALID_LOGIN);
        }

        Member member = mapper.findByLoginId(loginId);

        if (member == null || !encoder.matches(password, member.getPasswordHash())) {
            throw new BusinessException(ErrorCode.INVALID_LOGIN);
        }

        //meber는 비밀번호까지 가지고 있는데 필요한값만 내리기 위해 객체를 새로 생성하고 builder를 사용해서
        //가독성있게 값을 전달하고 원하는 값만 전달
        return LoginResult.builder()
                .memberId(member.getMemberId())
                .loginId(member.getLoginId())
                .role(member.getRole())
                .build();
    }

    public void signup(SignupReqDto signupReqDto) {

        String password = signupReqDto.getPassword();

        if (exceedsBcryptLimit(password)) {
            throw new BusinessException(ErrorCode.PASSWORD_TOO_LONG);
        }

        Member member = Member.builder()
                .loginId(signupReqDto.getLoginId().strip())
                .passwordHash(encoder.encode(password))
                .name(signupReqDto.getName().strip())
                .email(signupReqDto.getEmail().toLowerCase(java.util.Locale.ROOT))
                .role(signupReqDto.getRole())
                .build();

        int inserted = mapper.insert(member);
        //중복처리
        if (inserted == 0) {
            throw new BusinessException(ErrorCode.DUPLICATE_MEMBER);
        }
    }

    //일반적인 BCrypt 구현은 비밀번호 입력 길이가 최대 72바이트 제한
    private boolean exceedsBcryptLimit(String password) {
//        문자열을 UTF-8 인코딩 방식의 바이트 배열로 변환
        return password.getBytes(StandardCharsets.UTF_8).length > BCRYPT_MAX_BYTES;
    }
}
