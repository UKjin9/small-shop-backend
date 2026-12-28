package com.example.shop.member.controller;

import com.example.shop.common.auth.LoginSession;
import com.example.shop.member.dto.req.LoginReqDto;
import com.example.shop.member.dto.req.SignupReqDto;
import com.example.shop.member.dto.res.LoginResult;
import com.example.shop.member.dto.res.SessionResDto;
import com.example.shop.member.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class MemberController {
    private final MemberService service;
    private final LoginSession loginSession;

    @GetMapping("/session")
    public ResponseEntity<SessionResDto> session(
            @SessionAttribute(name = LoginSession.LOGIN_USER, required = false) LoginResult user) {
        if (user == null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(SessionResDto.from(user));
    }

    @PostMapping("/login")
    public SessionResDto login(@Valid @RequestBody LoginReqDto loginReqDto,
                               HttpServletRequest request, HttpServletResponse response) {

        LoginResult result = service.login(loginReqDto);
        loginSession.login(request, response, result);
        return SessionResDto.from(result);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(HttpSession session) {
        loginSession.logout(session);
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody SignupReqDto form) {

        service.signup(form);

    }
}
