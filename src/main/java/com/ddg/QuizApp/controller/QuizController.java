package com.ddg.QuizApp.controller;

import com.ddg.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/add-quiz")
    public ResponseEntity<String> addQuiz(@RequestParam String category, @RequestParam int noOfQuestions, @RequestParam String title) {

        return quizService.addQuiz(category, noOfQuestions, title);
    }
}
