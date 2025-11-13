package com.pigge.articlemanagementplatform.controller;

import com.pigge.articlemanagementplatform.constant.HttpStatus;
import com.pigge.articlemanagementplatform.entity.Result;
import com.pigge.articlemanagementplatform.entity.User;
import com.pigge.articlemanagementplatform.service.UserService;
import com.pigge.articlemanagementplatform.utils.JwtUtil;
import com.pigge.articlemanagementplatform.utils.Md5Util;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    //    用户注册
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$") String username,
                           @Pattern(regexp = "^\\S{5,16}$") String password) {

        //      detect if username is already registered
        if (userService.findUserByUsername(username) != null) {
            return Result.error(HttpStatus.CONFLICT, "用户名已存在");
        }
        userService.register(username, password);
        return Result.success("注册成功");
    }

    //   用户登陆
    @PostMapping("/login")
    public Result login(@Pattern(regexp = "^\\S{5,16}$") String username,
                        @Pattern(regexp = "^\\S{5,16}$") String password) {
        User user = userService.findUserByUsername(username);
//        用户名存在切密码匹配
        if (user == null ) {
            return Result.error(HttpStatus.NOT_FOUND, "用户不存在");
        }
        if(!Md5Util.checkPassword(password, user.getPassword())){
            return Result.error(HttpStatus.UNAUTHORIZED, "密码错误");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("username", user.getUsername());
        String token = JwtUtil.genToken(claims);
        return Result.success(token);
    }

//    验证用户

}
