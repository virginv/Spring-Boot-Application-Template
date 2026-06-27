package io.github.anantharajuc.sbtest.enums;

import static org.junit.Assert.*;

import org.junit.Test;

public class ApplicationLogEnumTest {

    @Test
    public void shouldHaveApplicationStartValue() {
        ApplicationLogEnum value = ApplicationLogEnum.APPLICATION_START;

        assertNotNull(value);
        assertEquals("APPLICATION_START", value.name());
    }

    @Test
    public void shouldHaveCorrectNumberOfValues() {
        ApplicationLogEnum[] values = ApplicationLogEnum.values();

        assertEquals(1, values.length);
    }

    @Test
    public void valueOf_shouldReturnCorrectEnum() {
        ApplicationLogEnum value = ApplicationLogEnum.valueOf("APPLICATION_START");

        assertEquals(ApplicationLogEnum.APPLICATION_START, value);
    }

    @Test(expected = IllegalArgumentException.class)
    public void valueOf_shouldThrowForInvalidName() {
        ApplicationLogEnum.valueOf("INVALID");
    }
}
