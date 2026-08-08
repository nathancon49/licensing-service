package com.thoughtmechanix.licenses.controllers;

import com.thoughtmechanix.licenses.services.LicenseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LicenseServiceController.class)
class LicenseServiceControllerTest {

    private static final String BASE_URL = "/v1/organizations/{organizationId}/licenses/{licenseId}";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LicenseService licenseService;

    @Test
    void getLicenseReturnsLicenseForOrganization() throws Exception {
        mockMvc.perform(get(BASE_URL, "org-1", "license-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("license-1"))
                .andExpect(jsonPath("$.organizationId").value("org-1"))
                .andExpect(jsonPath("$.productName").value("Teleco"))
                .andExpect(jsonPath("$.licenseType").value("Seat"));
    }

    @Test
    void updateLicenseReturnsPutMessage() throws Exception {
        mockMvc.perform(put(BASE_URL, "org-1", "license-1"))
                .andExpect(status().isOk())
                .andExpect(content().string("This is the put"));
    }

    @Test
    void saveLicenseReturnsPostMessage() throws Exception {
        mockMvc.perform(post(BASE_URL, "org-1", "license-1"))
                .andExpect(status().isOk())
                .andExpect(content().string("This is the post"));
    }

    @Test
    void deleteLicenseReturnsNoContent() throws Exception {
        mockMvc.perform(delete(BASE_URL, "org-1", "license-1"))
                .andExpect(status().isNoContent());
    }
}
