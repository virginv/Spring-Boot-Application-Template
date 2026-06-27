package io.github.anantharajuc.sbtest.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import io.github.anantharajuc.sbtest.repository.ApplicationLogRepository;
import io.github.anantharajuc.sbtest.repository.PersonRepository;

import org.springframework.data.jpa.mapping.JpaMetamodelMappingContext;

@RunWith(SpringRunner.class)
@WebMvcTest(MScontroller.class)
@AutoConfigureMockMvc(addFilters = false)
@MockBean(JpaMetamodelMappingContext.class)
public class MScontrollerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonRepository personRepository;

    @MockBean
    private ApplicationLogRepository applicationLogRepository;

    @Test
    public void genericHello_shouldReturnWelcomeMessage() throws Exception {
        mockMvc.perform(get("/api/generic-hello"))
            .andExpect(status().isOk())
            .andExpect(content().string("Welcome to generic greetings"))
            .andExpect(header().string("CustomResponseHeader1", "CustomResponseHeaderValue1"))
            .andExpect(header().string("Custom-ResponseHeader-2", "Custom-Response-Header-Value-2"));
    }

    @Test
    public void personalizedHello_withName_shouldReturnPersonalizedMessage() throws Exception {
        mockMvc.perform(get("/api/personalized-hello").param("name", "Spring"))
            .andExpect(status().isOk())
            .andExpect(content().string("hello Spring"));
    }

    @Test
    public void personalizedHello_withoutName_shouldReturnDefaultMessage() throws Exception {
        mockMvc.perform(get("/api/personalized-hello"))
            .andExpect(status().isOk())
            .andExpect(content().string("hello World"));
    }

    @Test
    public void loggers_shouldReturnLoggingMessage() throws Exception {
        mockMvc.perform(get("/api/loggers"))
            .andExpect(status().isOk())
            .andExpect(content().string("logging"));
    }
}
