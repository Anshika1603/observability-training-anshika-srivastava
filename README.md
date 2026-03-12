# Spring Observability Demo - Anshika Srivastava

## Project Overview

This project demonstrates observability practices in a Spring Boot application.

The application exposes an Inventory API:

GET /inventory/{itemId}

To simulate realistic telemetry data, the service introduces:

- Random processing delays
- Random HTTP 500 errors

This allows Prometheus metrics and structured logs to capture both success and failure scenarios.

---

## Observability Stack

- Spring Boot
- Micrometer
- Prometheus
- Loki
- Grafana

---

## Metrics

Custom metric implemented:

inventory_requests_total{status="success"}
inventory_requests_total{status="error"}

Visualized in Grafana dashboard.

---

## Logs

Structured JSON logs generated using Logback + SLF4J.

Logs are aggregated using Loki and visualized in Grafana Explore.

---

## Screenshots

### Grafana Metrics Dashboard
![img_1.png](img_1.png)

### JSON Logs in Terminal
![img.png](img.png)