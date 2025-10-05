package com.niladri.Quora.app.mapper;

import com.niladri.Quora.app.dtos.questions.QuestionResponse;
import com.niladri.Quora.app.models.questions.Question;

public class Mapper {

    public static QuestionResponse mapToQuestionResponse(Question question) {
        return QuestionResponse.builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
