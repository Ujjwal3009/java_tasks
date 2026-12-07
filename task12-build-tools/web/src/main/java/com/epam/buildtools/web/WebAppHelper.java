package com.epam.buildtools.web;

import com.epam.buildtools.services.UserService;

public class WebAppHelper {

    private final UserService userService = new UserService();

    public String registerUser(String name) {
        userService.addUser(name);
        return "Registered " + userService.getAllUsers().size() + " user(s)";
    }
}
