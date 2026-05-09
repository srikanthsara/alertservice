package com.alert.kafka;

import com.alert.model.Alert;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AlertKafkaProducer {

    public void publish(Alert alert) {
        log.info("[Kafka stub] Alert event: id={} type={} riskBand={} customer={}",
                alert.getAlertId(), alert.getAlertType(),
                alert.getRiskBand(), alert.getCustomerId());
    }
}
