package com.alert.controller;

import com.alert.dto.AlertRequest;
import com.alert.dto.AlertResponse;
import com.alert.enums.AlertStatus;
import com.alert.enums.RiskBand;
import com.alert.service.AlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
@Tag(name = "Alert API", description = "AML / fraud alert management")
public class AlertController {

    private final AlertService alertService;

    @PostMapping
    @Operation(summary = "Create a new alert")
    public ResponseEntity<AlertResponse> createAlert(
            @RequestBody @Valid AlertRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(alertService.create(request));
    }

    @GetMapping
    @Operation(summary = "Get all alerts")
    public ResponseEntity<List<AlertResponse>> getAllAlerts() {
        return ResponseEntity.ok(alertService.getAll());
    }

    @GetMapping("/{alertId}")
    @Operation(summary = "Get alert by alertId (e.g. ALT-00001)")
    public ResponseEntity<AlertResponse> getAlertById(@PathVariable String alertId) {
        return ResponseEntity.ok(alertService.getById(alertId));
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get all alerts for a customer")
    public ResponseEntity<List<AlertResponse>> getByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(alertService.getByCustomer(customerId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get alerts by status")
    public ResponseEntity<List<AlertResponse>> getByStatus(@PathVariable AlertStatus status) {
        return ResponseEntity.ok(alertService.getByStatus(status));
    }

    @GetMapping("/risk/{riskBand}")
    @Operation(summary = "Get alerts by risk band")
    public ResponseEntity<List<AlertResponse>> getByRiskBand(@PathVariable RiskBand riskBand) {
        return ResponseEntity.ok(alertService.getByRiskBand(riskBand));
    }

    @PatchMapping("/{alertId}/status")
    @Operation(summary = "Update alert status")
    public ResponseEntity<AlertResponse> updateStatus(
            @PathVariable String alertId,
            @RequestParam AlertStatus status) {
        return ResponseEntity.ok(alertService.updateStatus(alertId, status));
    }

    @PatchMapping("/{alertId}/assign")
    @Operation(summary = "Assign alert to an analyst")
    public ResponseEntity<AlertResponse> assignAnalyst(
            @PathVariable String alertId,
            @RequestParam String analyst) {
        return ResponseEntity.ok(alertService.assignAnalyst(alertId, analyst));
    }

    @DeleteMapping("/{alertId}")
    @Operation(summary = "Delete an alert")
    public ResponseEntity<Void> deleteAlert(@PathVariable String alertId) {
        alertService.delete(alertId);
        return ResponseEntity.noContent().build();
    }
}
