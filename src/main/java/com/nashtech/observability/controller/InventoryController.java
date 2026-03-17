package com.nashtech.observability.controller;

import com.nashtech.observability.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<String> getItem(@PathVariable String itemId) {

        MDC.put("itemId", itemId);

        log.info("Received inventory request for itemId={}", itemId);

        try {

            String response = service.validateStock(itemId);

            log.info("Inventory validated successfully for itemId={}", itemId);

            return ResponseEntity.ok(response);

        } catch (RuntimeException ex) {

            log.error("Inventory validation failed for itemId={}", itemId, ex);

            return ResponseEntity.status(500)
                    .body("Internal Server Error");

        } finally {

            MDC.clear();

        }
    }
}