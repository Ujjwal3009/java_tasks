package com.epam.buildtools.admin;

import com.epam.buildtools.services.UserService;

public class AdminApp {

    private final UserService userService = new UserService();

    public String createAndGreet(String name) {
        userService.addUser(name);
        return "Admin created user: " + userService.getAllUsers().get(userService.getAllUsers().size() - 1);
    }

    public static void main(String[] args) {
        AdminApp app = new AdminApp();
        System.out.println(app.createAndGreet("admin"));
    }
}
