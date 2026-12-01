package com.hadil.shieldops;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ShieldOpsApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void randomTipReturnsATip() throws Exception {
        mvc.perform(get("/api/tips/random"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.tip").exists());
    }

    @Test
    void statusIsUp() throws Exception {
        mvc.perform(get("/api/status"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void securityHeadersArePresent() throws Exception {
        mvc.perform(get("/api/status"))
           .andExpect(header().string("X-Content-Type-Options", "nosniff"))
           .andExpect(header().string("X-Frame-Options", "DENY"));
    }

    @Test
    void sensitiveActuatorEndpointsAreHidden() throws Exception {
        mvc.perform(get("/actuator/env")).andExpect(status().isNotFound());
    }
}