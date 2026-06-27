package io.github.anantharajuc.sbtest.controller;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.anantharajuc.sbtest.model.Person;
import io.github.anantharajuc.sbtest.repository.ApplicationLogRepository;
import io.github.anantharajuc.sbtest.repository.PersonRepository;

import org.springframework.data.jpa.mapping.JpaMetamodelMappingContext;

@RunWith(SpringRunner.class)
@WebMvcTest(PersonController.class)
@AutoConfigureMockMvc(addFilters = false)
@MockBean(JpaMetamodelMappingContext.class)
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonRepository personRepository;

    @MockBean
    private ApplicationLogRepository applicationLogRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Person createTestPerson(Long id, String name, String gender, int age) {
        Person person = new Person();
        person.setId(id);
        person.setName(name);
        person.setGender(gender);
        person.setAge(age);
        return person;
    }

    @Test
    public void getAllPersons_shouldReturnListOfPersons() throws Exception {
        List<Person> persons = Arrays.asList(
            createTestPerson(1L, "John", "Male", 30),
            createTestPerson(2L, "Jane", "Female", 25)
        );
        when(personRepository.findAll()).thenReturn(persons);

        mockMvc.perform(get("/api/person"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(jsonPath("$[0].name", is("John")))
            .andExpect(jsonPath("$[0].gender", is("Male")))
            .andExpect(jsonPath("$[0].age", is(30)))
            .andExpect(jsonPath("$[1].name", is("Jane")))
            .andExpect(jsonPath("$[1].gender", is("Female")))
            .andExpect(jsonPath("$[1].age", is(25)));

        verify(personRepository, times(1)).findAll();
    }

    @Test
    public void getAllPersons_shouldReturnEmptyList() throws Exception {
        when(personRepository.findAll()).thenReturn(Arrays.asList());

        mockMvc.perform(get("/api/person"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    public void getPersonById_shouldReturnPerson() throws Exception {
        Person person = createTestPerson(1L, "John", "Male", 30);
        when(personRepository.findById(1L)).thenReturn(Optional.of(person));

        mockMvc.perform(get("/api/person/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name", is("John")))
            .andExpect(jsonPath("$.gender", is("Male")))
            .andExpect(jsonPath("$.age", is(30)));

        verify(personRepository, times(1)).findById(1L);
    }

    @Test
    public void getPersonById_shouldReturn404WhenNotFound() throws Exception {
        when(personRepository.findById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/person/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    public void createPerson_shouldReturnCreatedPerson() throws Exception {
        Person person = createTestPerson(1L, "John", "Male", 30);
        when(personRepository.save(any(Person.class))).thenReturn(person);

        mockMvc.perform(post("/api/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(person)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name", is("John")))
            .andExpect(jsonPath("$.gender", is("Male")))
            .andExpect(jsonPath("$.age", is(30)));

        verify(personRepository, times(1)).save(any(Person.class));
    }

    @Test
    public void deletePerson_shouldReturnOk() throws Exception {
        Person person = createTestPerson(1L, "John", "Male", 30);
        when(personRepository.findById(1L)).thenReturn(Optional.of(person));
        doNothing().when(personRepository).delete(any(Person.class));

        mockMvc.perform(delete("/api/person/1"))
            .andExpect(status().isOk());

        verify(personRepository, times(1)).findById(1L);
        verify(personRepository, times(1)).delete(person);
    }

    @Test
    public void deletePerson_shouldReturn404WhenNotFound() throws Exception {
        when(personRepository.findById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/person/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    public void updatePerson_shouldReturnUpdatedPerson() throws Exception {
        Person existingPerson = createTestPerson(1L, "John", "Male", 30);
        Person updatedDetails = createTestPerson(null, "John Updated", "Male", 31);
        Person savedPerson = createTestPerson(1L, "John Updated", "Male", 31);

        when(personRepository.findById(1L)).thenReturn(Optional.of(existingPerson));
        when(personRepository.save(any(Person.class))).thenReturn(savedPerson);

        mockMvc.perform(put("/api/person/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedDetails)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name", is("John Updated")))
            .andExpect(jsonPath("$.gender", is("Male")))
            .andExpect(jsonPath("$.age", is(31)));

        verify(personRepository, times(1)).findById(1L);
        verify(personRepository, times(1)).save(any(Person.class));
    }

    @Test
    public void updatePerson_shouldReturn404WhenNotFound() throws Exception {
        Person updatedDetails = createTestPerson(null, "John Updated", "Male", 31);
        when(personRepository.findById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/person/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedDetails)))
            .andExpect(status().isNotFound());
    }
}
