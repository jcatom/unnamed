package com.jml1024.common.security.service.filter;

import com.jml1024.common.security.service.handler.LoginAuthenticationSuccessHandler;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.servlet.function.ServerRequest;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class LoginAuthenticationFilter extends AbstractAuthenticationProcessingFilter {
    private final static RequestMatcher DEFAULT_ANT_PATH_REQUEST_MATCHER = PathPatternRequestMatcher.withDefaults().matcher(HttpMethod.POST, "/login");
    private List<HttpMessageConverter<?>> messageConverters;

    public LoginAuthenticationFilter(List<HttpMessageConverter<?>> messageConverters) {
        super(DEFAULT_ANT_PATH_REQUEST_MATCHER);
        this.setAuthenticationSuccessHandler(new LoginAuthenticationSuccessHandler());
        this.messageConverters = messageConverters;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException, ServletException {
        Map map = ServerRequest.create(request, messageConverters).body(Map.class);
        return new UsernamePasswordAuthenticationToken(map.get("username"), map.get("password"));
    }
}
