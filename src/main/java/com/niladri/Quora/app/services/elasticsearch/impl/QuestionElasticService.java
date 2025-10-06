package com.niladri.Quora.app.services.elasticsearch.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.niladri.Quora.app.models.elasticsearch.QuestionElasticDocument;
import com.niladri.Quora.app.models.questions.Question;
import com.niladri.Quora.app.repositories.elasticsearch.QuestionElasticRepository;
import com.niladri.Quora.app.services.elasticsearch.IQuestionElasticService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionElasticService implements IQuestionElasticService {

  private final QuestionElasticRepository questionElasticRepository;

  @Override
  public void createQuestionIndex(Question question) {
      log.info("Creating question index for question in elastic search: {}", question);
    QuestionElasticDocument document = QuestionElasticDocument.builder()
        .id(question.getId())
        .title(question.getTitle())
        .content(question.getContent())
        .build();

    questionElasticRepository.save(document);
    log.info("Question index created successfully: {}", document);
  }
}
