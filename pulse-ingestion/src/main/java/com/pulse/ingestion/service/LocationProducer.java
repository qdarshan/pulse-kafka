package com.pulse.ingestion.service;

import com.pulse.commons.constants.KafkaConstants;
import com.pulse.commons.model.Location;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LocationProducer {

  private final KafkaTemplate<String, Location> kafkaTemplate;

  public LocationProducer(KafkaTemplate<String, Location> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void send(Location location) {
    kafkaTemplate.send(
        KafkaConstants.DRIVER_LOCATION_TOPIC,
        location.driverId(),
        location);
  }
}
