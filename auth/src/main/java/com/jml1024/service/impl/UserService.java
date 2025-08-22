package com.jml1024.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jml1024.entity.User;
import com.jml1024.mapper.UserMapper;
import com.jml1024.service.IUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService extends ServiceImpl<UserMapper, User> implements IUserService {

}
