package com.niladri.Quora.app.services.answers;

import com.niladri.Quora.app.dtos.answers.AnswerRequest;
import com.niladri.Quora.app.dtos.answers.AnswerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IAnswerService {
    public Mono<AnswerResponse> createAnswer(AnswerRequest answerRequest);

    public Mono<AnswerResponse> getAnswerById(String id);

    public Mono<AnswerResponse> updateAnswer(String id, AnswerRequest answerRequest);

    public Mono<Void> deleteAnswer(String id);

    public Flux<AnswerResponse> getAllAnswers();

    public Flux<AnswerResponse> getAnswersByQuestionId(String questionId);

    public Mono<Long> getAnswerCountByQuestionId(String questionId);

    public Flux<AnswerResponse> getAnswersByQuestionIdOrderByCreatedAtDesc(String questionId);

    public Flux<AnswerResponse> getAnswersByQuestionIdOrderByCreatedAtAsc(String questionId);
}
