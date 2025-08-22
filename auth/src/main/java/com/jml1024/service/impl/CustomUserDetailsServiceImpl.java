package com.jml1024.service.impl;

import com.jml1024.entity.User;
import com.jml1024.security.model.userdetails.CustomUserDetails;
import com.jml1024.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    private final IUserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.lambdaQuery().eq(User::getUsername, username).one();

        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }
        return new CustomUserDetails()
                .setId(user.getId())
                .setUsername(user.getUsername())
                .setPassword(user.getPassword())
                .setNickname(user.getNickname())
                .setAvatar(user.getAvatar())
                .setEmail(user.getEmail())
                .setMobile(user.getMobile())
                .setEnabled(user.isEnabled())
                .setAccountNonExpired(Boolean.TRUE)
                .setAccountNonLocked(Boolean.TRUE)
                .setCredentialsNonExpired(Boolean.TRUE);
    }
}
