package com.niladri.Quora.app.controllers.questions;

import com.niladri.Quora.app.dtos.questions.QuestionRequest;
import com.niladri.Quora.app.dtos.questions.QuestionResponse;
import com.niladri.Quora.app.models.elasticsearch.QuestionElasticDocument;
import com.niladri.Quora.app.services.questions.IQuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/questions/core")
@RequiredArgsConstructor
@Slf4j
public class QuestionController {

    private final IQuestionService questionService;

    @PostMapping("/")
    public Mono<QuestionResponse> createQuestion(@RequestBody QuestionRequest questionRequest) {
        return questionService.createQuestion(questionRequest)
                .doOnSuccess(response -> log.info("Question created successfully: {}", response))
                .doOnError(error -> log.error("Failed to create question: {}", error.getMessage()))
                ;
    }

    @GetMapping("/{id}")
    public Mono<QuestionResponse> getQuestionById(@PathVariable String id) {
        return questionService.getQuestionById(id)
                .doOnSuccess(response -> log.info("Question retrieved successfully: {}", response))
                .doOnError(error -> log.error("Failed to retrieve question: {}", error.getMessage()))
                ;
    }

    @GetMapping("/get")
    public Flux<QuestionResponse> getAllQuestions(
            @RequestParam(required = false) String cursor,
            @RequestParam(defaultValue = "10") int size
    ) {
        return questionService.getAllQuestions(cursor, size)
                .doOnError(error -> log.error("Failed to retrieve questions: {}", error.getMessage()))
                .doOnComplete(() -> log.info("Questions retrieved successfully"))
                ;
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteQuestion(@PathVariable String id) {
        return questionService.deleteQuestion(id)
                .doOnSuccess(response -> log.info("Question deleted successfully: {}", response))
                .doOnError(error -> log.error("Failed to delete question: {}", error.getMessage()))
                ;
    }

    @GetMapping("/elastic")
    public List<QuestionElasticDocument> getAllQuestionsFromElastic(@RequestParam String query) {
        return questionService.getAllQuestionsFromElastic(query);
    }


}
