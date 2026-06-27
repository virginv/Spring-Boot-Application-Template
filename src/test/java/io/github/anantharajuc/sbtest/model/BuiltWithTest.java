package io.github.anantharajuc.sbtest.model;

import static org.junit.Assert.*;

import java.util.Date;

import org.junit.Test;

public class BuiltWithTest {

    @Test
    public void noArgConstructor_shouldCreateInstance() {
        BuiltWith builtWith = new BuiltWith();

        assertNotNull(builtWith);
    }

    @Test
    public void parameterizedConstructor_shouldSetFields() {
        Date created = new Date();
        Date updated = new Date();

        BuiltWith builtWith = new BuiltWith("Spring Boot", "2.2.1", "Web Framework", "https://spring.io", created, updated);

        assertEquals("Spring Boot", builtWith.getName());
        assertEquals("2.2.1", builtWith.getVersion());
        assertEquals("Web Framework", builtWith.getDescription());
        assertEquals("https://spring.io", builtWith.getLink());
        assertEquals(created, builtWith.getCreatedAt());
        assertEquals(updated, builtWith.getUpdatedAt());
    }

    @Test
    public void settersAndGetters_shouldWorkCorrectly() {
        BuiltWith builtWith = new BuiltWith();
        Date now = new Date();

        builtWith.setId(1);
        builtWith.setName("Maven");
        builtWith.setVersion("3.6.0");
        builtWith.setDescription("Build tool");
        builtWith.setLink("https://maven.apache.org");
        builtWith.setCreatedAt(now);
        builtWith.setUpdatedAt(now);

        assertEquals(Integer.valueOf(1), builtWith.getId());
        assertEquals("Maven", builtWith.getName());
        assertEquals("3.6.0", builtWith.getVersion());
        assertEquals("Build tool", builtWith.getDescription());
        assertEquals("https://maven.apache.org", builtWith.getLink());
        assertEquals(now, builtWith.getCreatedAt());
        assertEquals(now, builtWith.getUpdatedAt());
    }

    @Test
    public void toString_shouldContainAllFields() {
        Date now = new Date();
        BuiltWith builtWith = new BuiltWith("Lombok", "1.18.10", "Code generator", "https://lombok.org", now, now);
        builtWith.setId(5);

        String result = builtWith.toString();

        assertTrue(result.contains("Lombok"));
        assertTrue(result.contains("1.18.10"));
        assertTrue(result.contains("Code generator"));
        assertTrue(result.contains("https://lombok.org"));
        assertTrue(result.contains("id=5"));
    }

    @Test
    public void allArgsConstructor_shouldSetAllFieldsIncludingId() {
        Date now = new Date();
        BuiltWith builtWith = new BuiltWith(10, "Flyway", "6.0", "DB migration", "https://flywaydb.org", now, now);

        assertEquals(Integer.valueOf(10), builtWith.getId());
        assertEquals("Flyway", builtWith.getName());
        assertEquals("6.0", builtWith.getVersion());
        assertEquals("DB migration", builtWith.getDescription());
        assertEquals("https://flywaydb.org", builtWith.getLink());
    }
}
