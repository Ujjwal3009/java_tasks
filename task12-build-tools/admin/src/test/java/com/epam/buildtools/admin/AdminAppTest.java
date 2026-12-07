package com.epam.buildtools.admin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdminAppTest {

    @Test
    void testCreateAndGreet() {
        AdminApp app = new AdminApp();
        String msg = app.createAndGreet("bob");
        assertEquals("Admin created user: Bob", msg);
    }
}
