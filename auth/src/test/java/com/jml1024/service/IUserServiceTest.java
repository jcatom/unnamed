package com.jml1024.service;

import com.jml1024.Auth;
import com.jml1024.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Slf4j
@SpringBootTest(classes = Auth.class)
class IUserServiceTest {

    @Autowired
    public IUserService userService;

    @Test
    public void save() {
        PasswordEncoder passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        log.info("测试保存");
        User user = new User();
        user.setUsername("jml1024");
        user.setPassword(passwordEncoder.encode("123456"));
        userService.save(user);
    }

    @Test
    public void update() {
        User user = userService.lambdaQuery().eq(User::getUsername, "jml1024").one();
        log.info("old version:[{}]", user.getVersion());
        user.setUpdateTime(LocalDateTime.now());
        userService.updateById(user);
        user = userService.lambdaQuery().eq(User::getUsername, "jml1024").one();
        log.info("now version:[{}]", user.getVersion());
    }

}