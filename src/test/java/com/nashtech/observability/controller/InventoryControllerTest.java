package com.nashtech.observability.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@AutoConfigureMockMvc
class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    MeterRegistry meterRegistry;

    @Test
    void shouldRecordMetrics() throws Exception {

        mockMvc.perform(get("/inventory/1"));

        Counter success =
                meterRegistry.find("inventory_requests")
                        .tag("status", "success")
                        .counter();

        Counter error =
                meterRegistry.find("inventory_requests")
                        .tag("status", "error")
                        .counter();

        assertTrue(success.count() + error.count() > 0);
    }
}