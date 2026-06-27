package io.github.anantharajuc.sbtest.model;

import static org.junit.Assert.*;

import org.junit.Test;

public class PersonTest {

    @Test
    public void shouldSetAndGetName() {
        Person person = new Person();
        person.setName("John Doe");

        assertEquals("John Doe", person.getName());
    }

    @Test
    public void shouldSetAndGetGender() {
        Person person = new Person();
        person.setGender("Male");

        assertEquals("Male", person.getGender());
    }

    @Test
    public void shouldSetAndGetAge() {
        Person person = new Person();
        person.setAge(30);

        assertEquals(30, person.getAge());
    }

    @Test
    public void shouldInheritBaseEntityFields() {
        Person person = new Person();
        person.setId(1L);

        assertEquals(Long.valueOf(1L), person.getId());
    }

    @Test
    public void shouldSetAllFieldsTogether() {
        Person person = new Person();
        person.setId(5L);
        person.setName("Jane");
        person.setGender("Female");
        person.setAge(25);

        assertEquals(Long.valueOf(5L), person.getId());
        assertEquals("Jane", person.getName());
        assertEquals("Female", person.getGender());
        assertEquals(25, person.getAge());
    }
}
