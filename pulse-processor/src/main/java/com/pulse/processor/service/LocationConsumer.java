package com.pulse.processor.service;

import com.pulse.commons.constants.KafkaConstants;
import com.pulse.commons.model.Location;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LocationConsumer {

    private static final Logger log = LoggerFactory.getLogger(LocationConsumer.class);

    @KafkaListener(topics = KafkaConstants.DRIVER_LOCATION_TOPIC, groupId = "pulse-processor-group")
    public void consume(Location location) {
        log.info("Received location {}", location);
    }

}

