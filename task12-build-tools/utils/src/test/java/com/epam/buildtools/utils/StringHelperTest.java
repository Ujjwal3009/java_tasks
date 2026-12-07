package com.epam.buildtools.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringHelperTest {

    @Test
    void testIsBlank() {
        assertTrue(StringHelper.isBlank(null));
        assertTrue(StringHelper.isBlank("   "));
        assertFalse(StringHelper.isBlank("hello"));
    }

    @Test
    void testCapitalize() {
        assertEquals("Hello", StringHelper.capitalize("hello"));
        assertNull(StringHelper.capitalize(null));
    }
}
