package com.niladri.Quora.app.repositories.questions;

import com.niladri.Quora.app.models.questions.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String> {
    Flux<Question> findByCreatedAtGreaterThanOrderByCreatedAtAsc(LocalDateTime cursorTimestamp, Pageable pageable);

    Flux<Question> findTop10ByOrderByCreatedAtAsc();
}
