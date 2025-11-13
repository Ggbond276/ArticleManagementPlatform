package com.pigge.articlemanagementplatform.service.impl;

import com.pigge.articlemanagementplatform.entity.User;
import com.pigge.articlemanagementplatform.mapper.UserMapper;
import com.pigge.articlemanagementplatform.service.UserService;
import com.pigge.articlemanagementplatform.utils.Md5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
//     find user by username
    @Override
    public User findUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
//     register user
//     用户密码在注册时需要进行加密存储
    @Override
    public void register(String username, String password) {
//        加密
        String md5String = Md5Util.getMD5String(password);
        userMapper.add(username, md5String);
    }
}
