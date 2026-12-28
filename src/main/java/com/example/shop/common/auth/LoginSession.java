package com.example.shop.common.auth;

import com.example.shop.member.dto.res.LoginResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoginSession {
    public static final String LOGIN_USER = "loginUser";

    private final SecurityContextRepository repository;

    public void login(HttpServletRequest request, HttpServletResponse response, LoginResult user) {
        var previous = request.getSession(false);
        if (previous != null) previous.invalidate();
        request.getSession(true).setAttribute(LOGIN_USER, user);

        var authority = new SimpleGrantedAuthority(user.getRole().name());
        var authentication = UsernamePasswordAuthenticationToken.authenticated(
                user.getLoginId(), null, List.of(authority));
        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        repository.saveContext(context, request, response);
    }

    public void logout(HttpSession session) {
        SecurityContextHolder.clearContext();
        session.invalidate();
    }
}
