package com.epam.buildtools.web;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WebAppHelperTest {

    @Test
    void testRegisterUser() {
        WebAppHelper helper = new WebAppHelper();
        assertEquals("Registered 1 user(s)", helper.registerUser("emma"));
    }
}
