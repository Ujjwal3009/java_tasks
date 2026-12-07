package com.epam.buildtools.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    void testAddAndGetUsers() {
        UserService service = new UserService();
        service.addUser("john");
        service.addUser("alice");

        assertEquals(2, service.getAllUsers().size());
        assertEquals("John", service.getAllUsers().get(0));
    }

    @Test
    void testEmptyNameThrows() {
        UserService service = new UserService();
        assertThrows(IllegalArgumentException.class, () -> service.addUser("  "));
    }
}
