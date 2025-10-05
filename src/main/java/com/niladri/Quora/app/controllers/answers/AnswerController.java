package com.niladri.Quora.app.controllers.answers;

import com.niladri.Quora.app.services.answers.IAnswerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/questions/core")
@RequiredArgsConstructor
@Slf4j
public class AnswerController {
    private final IAnswerService answerService;


}
