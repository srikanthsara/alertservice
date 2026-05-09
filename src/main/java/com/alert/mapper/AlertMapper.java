package com.alert.mapper;

import com.alert.dto.AlertRequest;
import com.alert.dto.AlertResponse;
import com.alert.enums.AlertStatus;
import com.alert.model.Alert;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AlertMapper {

    public Alert toEntity(AlertRequest request) {
        LocalDateTime now = LocalDateTime.now();
        return Alert.builder()
                .alertId(request.getAlertId())
                .customerId(request.getCustomerId())
                .alertType(request.getAlertType())
                .riskBand(request.getRiskBand())
                .amount(request.getAmount())
                .currency(request.getCurrency().toUpperCase())
                .triggeredAt(request.getTriggeredAt())
                // Default to NEW if caller omits status
                .status(request.getStatus() != null ? request.getStatus() : AlertStatus.NEW)
                .assignedAnalyst(request.getAssignedAnalyst())
                .flaggedRules(request.getFlaggedRules())
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public AlertResponse toResponse(Alert alert) {
        return AlertResponse.builder()
                .alertId(alert.getAlertId())
                .customerId(alert.getCustomerId())
                .alertType(alert.getAlertType())
                .riskBand(alert.getRiskBand())
                .amount(alert.getAmount())
                .currency(alert.getCurrency())
                .triggeredAt(alert.getTriggeredAt())
                .status(alert.getStatus())
                .assignedAnalyst(alert.getAssignedAnalyst())
                .flaggedRules(alert.getFlaggedRules())
                .createdAt(alert.getCreatedAt())
                .updatedAt(alert.getUpdatedAt())
                .build();
    }
}
