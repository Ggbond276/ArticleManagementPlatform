package com.pigge.articlemanagementplatform.controller;

import com.pigge.articlemanagementplatform.entity.Result;
import com.pigge.articlemanagementplatform.entity.User;
import com.pigge.articlemanagementplatform.service.UserService;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^[a-zA-Z0-9_]{6,12}$") String username,
                           @Pattern(regexp = "^[a-zA-Z0-9_]{6,12}$") String password) {

        //      detect if username is already registered
        if (userService.findUserByUsername(username) != null) {
            return Result.error("用户名已存在");
        }
        userService.register(username, password);
        return Result.success("注册成功");
    }


}
