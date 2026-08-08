package com.thoughtmechanix.licenses.services;

import com.thoughtmechanix.licenses.model.License;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;

class LicenseServiceTest {

    private final LicenseService licenseService = new LicenseService();

    @Test
    void getLicenseReturnsLicenseWithRequestedIdAndRandomOrganization() {
        License license = licenseService.getLicense("license-1");

        assertThat(license.getId()).isEqualTo("license-1");
        assertThat(license.getProductName()).isEqualTo("Test Product Name");
        assertThat(license.getLicenseType()).isEqualTo("PerSeat");
        assertThat(UUID.fromString(license.getOrganizationId())).isNotNull();
    }

    @Test
    void mutatingOperationsAreNoOps() {
        License license = licenseService.getLicense("license-2");

        assertThatNoException().isThrownBy(() -> {
            licenseService.saveLicense(license);
            licenseService.updateLicense(license);
            licenseService.deleteLicense(license);
        });
    }
}
