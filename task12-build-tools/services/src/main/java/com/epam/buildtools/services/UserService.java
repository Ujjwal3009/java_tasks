package com.epam.buildtools.services;

import com.epam.buildtools.utils.StringHelper;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final List<String> users = new ArrayList<>();

    public void addUser(String name) {
        if (StringHelper.isBlank(name)) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        users.add(StringHelper.capitalize(name));
    }

    public List<String> getAllUsers() {
        return new ArrayList<>(users);
    }
}
