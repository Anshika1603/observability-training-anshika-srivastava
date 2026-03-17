package com.nashtech.observability.service;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.Random;

@Service
@Slf4j
public class InventoryService {

    private final Tracer tracer;

    public InventoryService(Tracer tracer) {
        this.tracer = tracer;
    }

    @SneakyThrows
    public String validateStock(String itemId){

        Span span = tracer.nextSpan().name("validateStock").start();

        try (Tracer.SpanInScope ws = tracer.withSpan(span)) {

            span.tag("item.id", itemId);

            // simulate delay
            Thread.sleep((long) (Math.random() * 1000));

            // simulate random error
            if (Math.random() > 0.7) {
                throw new RuntimeException("Stock validation failed");
            }

            return "Stock available for item " + itemId;

        } catch (Exception e) {
            span.error(e);
            throw e;
        } finally {
            span.end();
        }
    }
}
