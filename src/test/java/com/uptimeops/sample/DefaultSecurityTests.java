
package com.uptimeops.sample;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
    "demo.failure.enabled=false"
})
@AutoConfigureMockMvc
class DefaultSecurityTests {

    @Autowired
    private MockMvc mockMvc;

    // Test 8: Failure endpoints are disabled
    @Test
    void shouldDisableFailureEndpointsByDefault() throws Exception {

        mockMvc.perform(post("/demo/fail"))
                .andExpect(status().isNotFound());

        mockMvc.perform(post("/demo/reset"))
                .andExpect(status().isNotFound());
    }
}
