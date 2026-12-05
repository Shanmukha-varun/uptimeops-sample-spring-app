
package com.uptimeops.sample;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@SpringBootTest(properties = {
    "demo.failure.enabled=true",
    "demo.failure.token=unit-test-token"
})
@AutoConfigureMockMvc
class SampleApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DemoHealthIndicator healthIndicator;

    @Autowired
    private BuildProperties buildProperties;

    @BeforeEach
    void prepareTest() {
        healthIndicator.resetHealth();
    }

    @AfterEach
    void cleanUp() {
        healthIndicator.resetHealth();
    }

    // Test 1: Application starts successfully
    @Test
    void contextLoads() {
    }

    // Test 2: Product API returns six products
    @Test
    void shouldReturnAllProducts() throws Exception {

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(6)));
    }

    // Test 3: Verify product information
    @Test
    void shouldReturnCorrectProductDetails() throws Exception {

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Wireless Headphones"))
                .andExpect(jsonPath("$[0].price").value(1499));
    }

    // Test 4: Verify application version
    @Test
    void shouldReturnApplicationVersion() throws Exception {

        mockMvc.perform(get("/api/version"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.application")
                        .value("DemoShop"))
                .andExpect(jsonPath("$.version")
                        .value(buildProperties.getVersion()))
                .andExpect(jsonPath("$.artifact")
                        .value("sample-app"));
    }

    // Test 5: Application health is UP
    @Test
    void shouldReportHealthyApplication() throws Exception {

        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    // Test 6: Reject unauthorized failure requests
    @Test
    void shouldRejectUnauthorizedFailure() throws Exception {

        mockMvc.perform(post("/demo/fail"))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/demo/fail")
                .header("X-Demo-Token", "incorrect-token"))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    // Test 7: Simulate failure and restore health
    @Test
    void shouldSimulateAndRestoreFailure() throws Exception {

        mockMvc.perform(post("/demo/fail")
                .header("X-Demo-Token", "unit-test-token"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DOWN"));

        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value("DOWN"));

        mockMvc.perform(post("/demo/reset")
                .header("X-Demo-Token", "unit-test-token"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));

        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
