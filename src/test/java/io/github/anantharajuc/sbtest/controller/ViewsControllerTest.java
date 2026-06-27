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

import org.springframework.data.jpa.mapping.JpaMetamodelMappingContext;

@RunWith(SpringRunner.class)
@WebMvcTest(ViewsController.class)
@AutoConfigureMockMvc(addFilters = false)
@MockBean(JpaMetamodelMappingContext.class)
public class ViewsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ApplicationLogRepository applicationLogRepository;

    @Test
    public void bootstrap_shouldReturnBootstrapView() throws Exception {
        mockMvc.perform(get("/view/bootstrap"))
            .andExpect(status().isOk())
            .andExpect(view().name("Bootstrap-View"))
            .andExpect(model().attribute("appName", "Spring boot microservice app template"));
    }

    @Test
    public void angular_shouldReturnAngularView() throws Exception {
        mockMvc.perform(get("/view/angular"))
            .andExpect(status().isOk())
            .andExpect(view().name("Angular-View"))
            .andExpect(model().attribute("appName", "Spring boot microservice app template"));
    }

    @Test
    public void materialDesign_shouldReturnMaterialDesignView() throws Exception {
        mockMvc.perform(get("/view/material-design"))
            .andExpect(status().isOk())
            .andExpect(view().name("Material-Design-View"))
            .andExpect(model().attribute("appName", "Spring boot microservice app template"));
    }
}
