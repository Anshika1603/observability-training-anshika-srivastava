package com.nashtech.observability.controller;

import com.nashtech.observability.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        log.info("Received request for item {}", itemId);

        try {

            String item = service.fetchItem(itemId);

            log.debug("Item {} processed successfully", itemId);

            return ResponseEntity.ok(item);

        } catch (RuntimeException ex) {

            log.error("Error processing item {}", itemId, ex);

            return ResponseEntity.status(500)
                    .body("Internal error");

        }
        finally {

        MDC.clear();
    }
    }
}
