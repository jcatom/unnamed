package com.jml1024.common.security.service.config;


import com.jml1024.common.security.service.filter.LoginAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;

//@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, RequestMappingHandlerAdapter adapter) throws Exception {
        http.authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                // 过滤不用登录的接口
                                .requestMatchers("/login").permitAll()
                                .anyRequest().authenticated()
                )
                // 禁用 session
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                // 禁用表单登录
                .formLogin(AbstractHttpConfigurer::disable)
                // 禁用 CORS
                .cors(AbstractHttpConfigurer::disable)
                // 禁用 CSRF
                .csrf(AbstractHttpConfigurer::disable)
                .addFilterAt(new LoginAuthenticationFilter(adapter.getMessageConverters()), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
