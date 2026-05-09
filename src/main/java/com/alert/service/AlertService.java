package com.alert.service;

import com.alert.dto.AlertRequest;
import com.alert.dto.AlertResponse;
import com.alert.enums.AlertStatus;
import com.alert.enums.RiskBand;
import com.alert.kafka.AlertKafkaProducer;
import com.alert.mapper.AlertMapper;
import com.alert.model.Alert;
import com.alert.repository.AlertRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlertService {

    private final AlertRepository alertRepository;
    private final AlertMapper mapper;
    private final AlertKafkaProducer kafkaProducer;

    public AlertResponse create(AlertRequest request) {
        if (alertRepository.existsById(request.getAlertId())) {
            throw new IllegalArgumentException("Alert already exists: " + request.getAlertId());
        }
        Alert alert = mapper.toEntity(request);
        alertRepository.save(alert);
        kafkaProducer.publish(alert);
        log.info("Alert created: {} | type={} | riskBand={} | customer={}",
                alert.getAlertId(), alert.getAlertType(), alert.getRiskBand(), alert.getCustomerId());
        return mapper.toResponse(alert);
    }

    public AlertResponse getById(String alertId) {
        return mapper.toResponse(findOrThrow(alertId));
    }

    public List<AlertResponse> getAll() {
        return alertRepository.findAll()
                .stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public List<AlertResponse> getByCustomer(String customerId) {
        return alertRepository.findByCustomerId(customerId)
                .stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public List<AlertResponse> getByStatus(AlertStatus status) {
        return alertRepository.findByStatus(status)
                .stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public List<AlertResponse> getByRiskBand(RiskBand riskBand) {
        return alertRepository.findByRiskBand(riskBand)
                .stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public AlertResponse updateStatus(String alertId, AlertStatus newStatus) {
        Alert alert = findOrThrow(alertId);
        alert.setStatus(newStatus);
        alert.setUpdatedAt(LocalDateTime.now());
        alertRepository.save(alert);
        log.info("Alert {} status → {}", alertId, newStatus);
        return mapper.toResponse(alert);
    }

    public AlertResponse assignAnalyst(String alertId, String analyst) {
        Alert alert = findOrThrow(alertId);
        alert.setAssignedAnalyst(analyst);
        alert.setUpdatedAt(LocalDateTime.now());
        alertRepository.save(alert);
        log.info("Alert {} assigned to analyst '{}'", alertId, analyst);
        return mapper.toResponse(alert);
    }

    public void delete(String alertId) {
        if (!alertRepository.existsById(alertId)) {
            throw new EntityNotFoundException("Alert not found: " + alertId);
        }
        alertRepository.deleteById(alertId);
        log.info("Alert deleted: {}", alertId);
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private Alert findOrThrow(String alertId) {
        return alertRepository.findById(alertId)
                .orElseThrow(() -> new EntityNotFoundException("Alert not found: " + alertId));
    }
}
