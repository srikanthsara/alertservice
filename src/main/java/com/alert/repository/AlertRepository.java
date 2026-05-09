package com.alert.repository;

import com.alert.enums.AlertStatus;
import com.alert.enums.RiskBand;
import com.alert.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertRepository
        extends JpaRepository<Alert, String>,       // PK is now String (alertId)
        JpaSpecificationExecutor<Alert> {

    List<Alert> findByCustomerId(String customerId);

    List<Alert> findByStatus(AlertStatus status);

    List<Alert> findByRiskBand(RiskBand riskBand);

    List<Alert> findByCustomerIdAndStatus(String customerId, AlertStatus status);
}
