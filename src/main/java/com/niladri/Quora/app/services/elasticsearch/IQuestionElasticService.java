package com.niladri.Quora.app.services.elasticsearch;

import com.niladri.Quora.app.models.questions.Question;

public interface IQuestionElasticService {
    void createQuestionIndex(Question question);
}
