package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.User;

public interface AuthService {
    User register(User user);

    String login(String username, String password);

    User loginAndReturn(String username, String password);

    void logout();
}
