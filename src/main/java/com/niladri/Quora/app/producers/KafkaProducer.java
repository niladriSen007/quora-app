package com.niladri.Quora.app.producers;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.niladri.Quora.app.config.KafkaConfig;
import com.niladri.Quora.app.dtos.events.ViewCountEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

  private final KafkaTemplate<String, Object> kafkaTemplate;

  public void publishViewCountEvent(ViewCountEvent event) {
    kafkaTemplate.send(KafkaConfig.TOPIC_NAME, event.getTargetId(), event)
        .whenComplete((result, err) -> {
          if (err != null) {
            System.out.println("Error publishing view count event: " + err.getMessage());
          }
        });

  }
}
