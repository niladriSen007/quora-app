package com.niladri.Quora.app.services.answers.impl;

import org.springframework.stereotype.Service;

import com.niladri.Quora.app.dtos.answers.AnswerRequest;
import com.niladri.Quora.app.dtos.answers.AnswerResponse;
import com.niladri.Quora.app.repositories.answers.AnswerRepository;
import com.niladri.Quora.app.services.answers.IAnswerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnswerService implements IAnswerService {

    private final AnswerRepository answerRepository;

    @Override
    public Mono<AnswerResponse> createAnswer(AnswerRequest answerRequest) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<Void> deleteAnswer(String id) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Flux<AnswerResponse> getAllAnswers() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<AnswerResponse> getAnswerById(String id) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<Long> getAnswerCountByQuestionId(String questionId) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Flux<AnswerResponse> getAnswersByQuestionId(String questionId) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Flux<AnswerResponse> getAnswersByQuestionIdOrderByCreatedAtAsc(String questionId) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Flux<AnswerResponse> getAnswersByQuestionIdOrderByCreatedAtDesc(String questionId) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<AnswerResponse> updateAnswer(String id, AnswerRequest answerRequest) {
        // TODO Auto-generated method stub
        return null;
    }
}
