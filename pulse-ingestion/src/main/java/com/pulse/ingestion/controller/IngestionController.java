package com.pulse.ingestion.controller;

import com.pulse.commons.model.Location;
import com.pulse.ingestion.service.LocationProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IngestionController {

  private static final Logger log = LoggerFactory.getLogger(
      IngestionController.class);
  private final LocationProducer locationProducer;

  public IngestionController(LocationProducer locationProducer) {
    this.locationProducer = locationProducer;
  }

  @PostMapping("/api/location")
  public ResponseEntity<Void> ingest(@RequestBody Location location) {
    try {
      locationProducer.send(location);
    } catch (Exception e) {
      log.error(e.getMessage(), e);
      return ResponseEntity.internalServerError().build();
    }
    return ResponseEntity.accepted().build();
  }
}
