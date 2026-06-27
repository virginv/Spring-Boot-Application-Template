package io.github.anantharajuc.sbtest.exception;

import static org.junit.Assert.*;

import org.junit.Test;

public class ResourceNotFoundExceptionTest {

    @Test
    public void constructor_shouldSetFieldsCorrectly() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Person", "id", 1L);

        assertEquals("Person", exception.getResourceName());
        assertEquals("id", exception.getFieldName());
        assertEquals(1L, exception.getFieldValue());
    }

    @Test
    public void constructor_shouldFormatMessageCorrectly() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Person", "id", 42L);

        assertEquals("Person not found with id : '42'", exception.getMessage());
    }

    @Test
    public void constructor_shouldHandleStringFieldValue() {
        ResourceNotFoundException exception = new ResourceNotFoundException("User", "email", "test@example.com");

        assertEquals("User", exception.getResourceName());
        assertEquals("email", exception.getFieldName());
        assertEquals("test@example.com", exception.getFieldValue());
        assertEquals("User not found with email : 'test@example.com'", exception.getMessage());
    }

    @Test
    public void shouldBeRuntimeException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Person", "id", 1L);

        assertTrue(exception instanceof RuntimeException);
    }
}
