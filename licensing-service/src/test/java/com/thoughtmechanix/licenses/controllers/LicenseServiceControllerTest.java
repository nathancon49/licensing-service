package com.thoughtmechanix.licenses.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import com.thoughtmechanix.licenses.services.LicenseService;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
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

    private static final String BASE_PATH = "/v1/organizations/{organizationId}/licenses";

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LicenseService licenseService;

    @Test
    void getLicenseReturnsLicenseForOrganization() throws Exception {
        mockMvc.perform(get(BASE_PATH + "/{licenseId}", "org-1", "lic-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("lic-1"))
                .andExpect(jsonPath("$.organizationId").value("org-1"))
                .andExpect(jsonPath("$.productName").value("Teleco"))
                .andExpect(jsonPath("$.licenseType").value("Seat"));
    }

    @Test
    void updateLicenseReturnsPutMessage() throws Exception {
        mockMvc.perform(put(BASE_PATH + "/{licenseId}", "org-1", "lic-1"))
                .andExpect(status().isOk())
                .andExpect(content().string("This is the put"));
    }

    @Test
    void saveLicenseReturnsPostMessage() throws Exception {
        mockMvc.perform(post(BASE_PATH + "/{licenseId}", "org-1", "lic-1"))
                .andExpect(status().isOk())
                .andExpect(content().string("This is the post"));
    }

    @Test
    void deleteLicenseReturnsNoContent() throws Exception {
        mockMvc.perform(delete(BASE_PATH + "/{licenseId}", "org-1", "lic-1"))
                .andExpect(status().isNoContent());
    }
}
