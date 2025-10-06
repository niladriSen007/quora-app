package com.niladri.Quora.app.services.questions.impl;

import com.niladri.Quora.app.dtos.events.ViewCountEvent;
import com.niladri.Quora.app.dtos.questions.QuestionRequest;
import com.niladri.Quora.app.dtos.questions.QuestionResponse;
import com.niladri.Quora.app.mapper.Mapper;
import com.niladri.Quora.app.models.elasticsearch.QuestionElasticDocument;
import com.niladri.Quora.app.models.likes.TargetType;
import com.niladri.Quora.app.models.questions.Question;
import com.niladri.Quora.app.producers.KafkaProducer;
import com.niladri.Quora.app.repositories.elasticsearch.QuestionElasticRepository;
import com.niladri.Quora.app.repositories.questions.QuestionRepository;
import com.niladri.Quora.app.services.elasticsearch.IQuestionElasticService;
import com.niladri.Quora.app.services.questions.IQuestionService;
import com.niladri.Quora.app.utils.CursorUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;
    private final KafkaProducer kafkaProducer;
    private final QuestionElasticRepository questionElasticRepository;
    private final IQuestionElasticService questionElasticService;

    @Override
    public Mono<QuestionResponse> createQuestion(QuestionRequest questionRequest) {

        Question question = Question.builder()
                .title(questionRequest.getTitle())
                .content(questionRequest.getContent())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .views(0)
                .build();

        return questionRepository.save(question).map(savedQuestion -> {
            questionElasticService.createQuestionIndex(savedQuestion);
            return Mapper.mapToQuestionResponse(savedQuestion);
        })
                .doOnSuccess(response -> log.info("Question created successfully {}", response))
                .doOnError(error -> log.error("Failed to create question", error));
    }

    @Override
    public Mono<QuestionResponse> getQuestionById(String id) {
        return questionRepository.findById(id).map(Mapper::mapToQuestionResponse)
                .doOnSuccess(response -> {
                    log.info("Question retrieved successfully {}", response);
                    ViewCountEvent event = new ViewCountEvent(id, TargetType.QUESTION, LocalDateTime.now());
                    // Here, you would typically publish the event to Kafka
                    kafkaProducer.publishViewCountEvent(event);
                })
                .doOnError(error -> log.error("Failed to retrieve question", error));
    }

    @Override
    public Flux<QuestionResponse> getAllQuestions(String cursor, int size) {
        Pageable pageable = PageRequest.of(0, size);
        if (!CursorUtils.isValidCursor(cursor)) {
            return questionRepository.findTop10ByOrderByCreatedAtAsc()
                    .take(size)
                    .map(Mapper::mapToQuestionResponse)
                    .doOnComplete(() -> System.out.println("Questions fetched successfully"))
                    .doOnError((err) -> System.out.println("Failed to fetch questions " + err));
        } else {
            LocalDateTime cursorTimestamp = CursorUtils.parseCursor(cursor);
            return questionRepository.findByCreatedAtGreaterThanOrderByCreatedAtAsc(cursorTimestamp, pageable)
                    .map(Mapper::mapToQuestionResponse)
                    .doOnComplete(() -> System.out.println("Questions fetched successfully"))
                    .doOnError((err) -> System.out.println("Failed to fetch questions " + err));
        }
    }

    @Override
    public Mono<Void> deleteQuestion(String id) {
        return questionRepository.deleteById(id)
                .doOnSuccess(response -> log.info("Question deleted successfully {}", response))
                .doOnError(error -> log.error("Failed to delete question", error));
    }

    @Override
    public List<QuestionElasticDocument> getAllQuestionsFromElastic(String query) {
        return questionElasticRepository.findByTitleContainingOrContentContaining(query,query);
    }
}
