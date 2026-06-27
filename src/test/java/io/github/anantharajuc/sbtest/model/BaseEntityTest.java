package io.github.anantharajuc.sbtest.model;

import static org.junit.Assert.*;

import java.util.Date;

import org.junit.Test;

public class BaseEntityTest {

    @Test
    public void shouldSetAndGetId() {
        Person entity = new Person();
        entity.setId(1L);

        assertEquals(Long.valueOf(1L), entity.getId());
    }

    @Test
    public void shouldSetAndGetCreatedAt() {
        Person entity = new Person();
        Date now = new Date();
        entity.setCreatedAt(now);

        assertEquals(now, entity.getCreatedAt());
    }

    @Test
    public void shouldSetAndGetUpdatedAt() {
        Person entity = new Person();
        Date now = new Date();
        entity.setUpdatedAt(now);

        assertEquals(now, entity.getUpdatedAt());
    }

    @Test
    public void shouldHandleNullDates() {
        Person entity = new Person();

        assertNull(entity.getCreatedAt());
        assertNull(entity.getUpdatedAt());
    }

    @Test
    public void shouldBeSerializable() {
        Person entity = new Person();

        assertTrue(entity instanceof java.io.Serializable);
    }
}
