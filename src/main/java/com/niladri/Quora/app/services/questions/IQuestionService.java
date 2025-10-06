package com.niladri.Quora.app.services.questions;

import com.niladri.Quora.app.dtos.questions.QuestionRequest;
import com.niladri.Quora.app.dtos.questions.QuestionResponse;
import com.niladri.Quora.app.models.elasticsearch.QuestionElasticDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IQuestionService {
    Mono<QuestionResponse> createQuestion(QuestionRequest questionRequest);

    Mono<QuestionResponse> getQuestionById(String id);

    Flux<QuestionResponse> getAllQuestions(String cursor, int size);

    Mono<Void> deleteQuestion(String id);

    List<QuestionElasticDocument> getAllQuestionsFromElastic(String query);
}
