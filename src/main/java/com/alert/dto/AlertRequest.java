package com.alert.dto;

import com.alert.enums.AlertStatus;
import com.alert.enums.AlertType;
import com.alert.enums.RiskBand;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
public class AlertRequest {

    @NotBlank(message = "alertId is required")
    @Pattern(regexp = "ALT-\\d{5}", message = "alertId must match pattern ALT-XXXXX")
    private String alertId;

    @NotBlank(message = "customerId is required")
    private String customerId;

    @NotNull(message = "alertType is required")
    private AlertType alertType;

    @NotNull(message = "riskBand is required")
    private RiskBand riskBand;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "amount must be positive")
    private BigDecimal amount;

    @NotBlank(message = "currency is required")
    @Size(min = 3, max = 3, message = "currency must be a 3-letter ISO code")
    private String currency;

    @NotNull(message = "triggeredAt is required")
    private Instant triggeredAt;

    /** Defaults to NEW when not supplied. */
    private AlertStatus status;

    /** Optional — may be null when unassigned. */
    private String assignedAnalyst;

    @NotEmpty(message = "at least one flagged rule is required")
    private List<String> flaggedRules;
}
