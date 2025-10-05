package com.niladri.Quora.app.repositories.answers;

import com.niladri.Quora.app.models.answers.Answer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerRepository extends ReactiveMongoRepository<Answer,String> {

}
