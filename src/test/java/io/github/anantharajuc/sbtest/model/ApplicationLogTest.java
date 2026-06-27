package io.github.anantharajuc.sbtest.model;

import static org.junit.Assert.*;

import org.junit.Test;

import io.github.anantharajuc.sbtest.enums.ApplicationLogEnum;

public class ApplicationLogTest {

    @Test
    public void noArgConstructor_shouldCreateInstance() {
        ApplicationLog log = new ApplicationLog();

        assertNotNull(log);
    }

    @Test
    public void allArgsConstructor_shouldSetFields() {
        ApplicationLog log = new ApplicationLog(ApplicationLogEnum.APPLICATION_START, "App started");

        assertEquals(ApplicationLogEnum.APPLICATION_START, log.getEvent());
        assertEquals("App started", log.getDetails());
    }

    @Test
    public void settersAndGetters_shouldWorkCorrectly() {
        ApplicationLog log = new ApplicationLog();
        log.setEvent(ApplicationLogEnum.APPLICATION_START);
        log.setDetails("Application started successfully");

        assertEquals(ApplicationLogEnum.APPLICATION_START, log.getEvent());
        assertEquals("Application started successfully", log.getDetails());
    }

    @Test
    public void shouldInheritBaseEntityFields() {
        ApplicationLog log = new ApplicationLog();
        log.setId(100L);

        assertEquals(Long.valueOf(100L), log.getId());
    }

    @Test
    public void shouldHandleNullDetails() {
        ApplicationLog log = new ApplicationLog();
        log.setDetails(null);

        assertNull(log.getDetails());
    }
}
