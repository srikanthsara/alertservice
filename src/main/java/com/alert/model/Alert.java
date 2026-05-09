package com.alert.model;

import com.alert.enums.AlertStatus;
import com.alert.enums.AlertType;
import com.alert.enums.RiskBand;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "alerts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alert {

    /**
     * Human-readable business key, e.g. "ALT-00001".
     * Used as the primary key so lookups match the Postman payload directly.
     */
    @Id
    @Column(name = "alert_id", nullable = false, unique = true, length = 20)
    private String alertId;

    /** Business-side customer reference, e.g. "CUST-1042". */
    @Column(name = "customer_id", nullable = false, length = 20)
    private String customerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "alert_type", nullable = false, length = 50)
    private AlertType alertType;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_band", nullable = false, length = 20)
    private RiskBand riskBand;

    @Column(name = "amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency;

    /** UTC timestamp when the rule engine triggered the alert. */
    @Column(name = "triggered_at", nullable = false)
    private Instant triggeredAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AlertStatus status;

    /** Analyst username / ID assigned to work this alert. Nullable. */
    @Column(name = "assigned_analyst", length = 100)
    private String assignedAnalyst;

    /**
     * List of rule codes that fired, e.g. ["CASH_THRESHOLD", "MULTI_BRANCH"].
     * Stored as a simple element collection in a child table.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "alert_flagged_rules",
            joinColumns = @JoinColumn(name = "alert_id")
    )
    @Column(name = "rule_code", length = 50)
    private List<String> flaggedRules;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
