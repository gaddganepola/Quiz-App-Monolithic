package com.ddg.QuizApp.controller;

import com.ddg.QuizApp.model.Question;
import com.ddg.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/all-questions")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

}
