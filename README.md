## Day 2 – Distributed Tracing - Anshika Srivastava

### Tracing Architecture
Spring Boot → Micrometer Tracing → OTLP Exporter → OpenTelemetry Collector → Grafana Tempo

### Features Implemented
- Distributed tracing using Micrometer Tracing
- OpenTelemetry OTLP exporter
- OpenTelemetry Collector pipeline
- Custom span `validateStock`
- Span attribute `item.id`
- Log correlation with `traceId` and `spanId`
- Error simulation for root cause analysis

### Visual Proof

1. Tempo Gantt Chart showing nested span
![alt text](image-1.png)

2. Failed trace with HTTP 500 (red span)
![alt text](image-2.png)

3. Log ↔ Trace correlation between Loki and Tempo
![img_2.png](img_2.png)
