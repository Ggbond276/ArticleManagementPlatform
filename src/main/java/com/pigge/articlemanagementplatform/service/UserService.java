package com.pigge.articlemanagementplatform.service;


import com.pigge.articlemanagementplatform.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    User findUserByUsername(String username);

    void register(String username, String password);
}
