package com.alert.dto;

import com.alert.enums.AlertStatus;
import com.alert.enums.AlertType;
import com.alert.enums.RiskBand;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class AlertResponse {

    private String alertId;
    private String customerId;
    private AlertType alertType;
    private RiskBand riskBand;
    private BigDecimal amount;
    private String currency;
    private Instant triggeredAt;
    private AlertStatus status;
    private String assignedAnalyst;
    private List<String> flaggedRules;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
