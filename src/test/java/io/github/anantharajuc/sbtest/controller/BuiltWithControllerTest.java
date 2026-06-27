package io.github.anantharajuc.sbtest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.Date;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import io.github.anantharajuc.sbtest.model.BuiltWith;
import io.github.anantharajuc.sbtest.repository.ApplicationLogRepository;
import io.github.anantharajuc.sbtest.repository.BuiltWithRepository;

import org.springframework.data.jpa.mapping.JpaMetamodelMappingContext;

@RunWith(SpringRunner.class)
@WebMvcTest(BuiltWithController.class)
@AutoConfigureMockMvc(addFilters = false)
@MockBean(JpaMetamodelMappingContext.class)
public class BuiltWithControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BuiltWithRepository builtWithRepository;

    @MockBean
    private ApplicationLogRepository applicationLogRepository;

    @Test
    public void builtWith_shouldReturnViewWithData() throws Exception {
        BuiltWith item = new BuiltWith("Spring Boot", "2.2.1", "Framework", "https://spring.io", new Date(), new Date());
        PageImpl<BuiltWith> page = new PageImpl<>(Arrays.asList(item));
        when(builtWithRepository.findAll(any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/bw/tech-stack"))
            .andExpect(status().isOk())
            .andExpect(view().name("built_with"))
            .andExpect(model().attributeExists("data"));

        verify(builtWithRepository, times(1)).findAll(any(Pageable.class));
    }

    @Test
    public void builtWith_withPageParam_shouldPassPageToRepository() throws Exception {
        PageImpl<BuiltWith> page = new PageImpl<>(Arrays.asList());
        when(builtWithRepository.findAll(any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/bw/tech-stack").param("page", "2"))
            .andExpect(status().isOk())
            .andExpect(view().name("built_with"))
            .andExpect(model().attributeExists("data"));
    }
}
