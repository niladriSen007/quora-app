package com.niladri.Quora.app.consumers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.niladri.Quora.app.config.KafkaConfig;
import com.niladri.Quora.app.dtos.events.ViewCountEvent;
import com.niladri.Quora.app.repositories.questions.QuestionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaConsumer {

  private final QuestionRepository questionRepository;

  @KafkaListener(topics = KafkaConfig.TOPIC_NAME, groupId = "view-count-quora-group", containerFactory = "kafkaListenerContainerFactory")
  public void listenViewCountEvent(ViewCountEvent message) {
    questionRepository.findById(message.getTargetId())
        .flatMap(question -> {
          System.out.println("Received view count event: " + message);
          Integer currentViews = question.getViews() != null ? question.getViews() : 0;
          question.setViews(currentViews != null ? currentViews + 1 : 1);
          return questionRepository.save(question);
        })
        .subscribe(updatedQuestionView -> {
          System.out.println("Updated question views: " + updatedQuestionView.getViews());
        }, error -> {
          System.out.println("Error updating question views: " + error.getMessage());
        });
  }
}
