package com.nashtech.observability.service;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Slf4j
public class InventoryService {

    private final MeterRegistry meterRegistry;
    private final Random random = new Random();

    public InventoryService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public String fetchItem(String itemId) {

        try {

            int delay = random.nextInt(2000);
            Thread.sleep(delay);

            if (random.nextInt(10) < 3) {
                meterRegistry.counter("inventory_requests",
                        "status", "error").increment();

                throw new RuntimeException("Simulated failure");
            }

            meterRegistry.counter("inventory_requests",
                    "status", "success").increment();

            return "Item-" + itemId;

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
