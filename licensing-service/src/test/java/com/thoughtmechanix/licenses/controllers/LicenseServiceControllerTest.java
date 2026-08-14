package com.thoughtmechanix.licenses.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LicenseServiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getLicenseReturnsLicenseForOrganization() throws Exception {
        mockMvc.perform(get("/v1/organizations/e254f8c-c442-4ebe-a82a-e2fc1d1ff78a/licenses/f3831f8c-c338-4ebe-a82a-e2fc1d1ff78a"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("f3831f8c-c338-4ebe-a82a-e2fc1d1ff78a"))
                .andExpect(jsonPath("$.organizationId").value("e254f8c-c442-4ebe-a82a-e2fc1d1ff78a"))
                .andExpect(jsonPath("$.productName").value("Teleco"))
                .andExpect(jsonPath("$.licenseType").value("Seat"));
    }

    @Test
    void actuatorHealthIsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
