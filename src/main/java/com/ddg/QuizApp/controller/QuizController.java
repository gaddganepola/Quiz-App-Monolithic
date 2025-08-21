package com.ddg.QuizApp.controller;

import com.ddg.QuizApp.model.QuestionWrapper;
import com.ddg.QuizApp.model.Quiz;
import com.ddg.QuizApp.model.QuizResponse;
import com.ddg.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/add-quiz")
    public ResponseEntity<String> addQuiz(@RequestParam String category, @RequestParam int noOfQuestions, @RequestParam String title) {

        return quizService.addQuiz(category, noOfQuestions, title);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quiz> getQuiz(@PathVariable int id) {
        return quizService.getQuiz(id);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromQuiz(@PathVariable int id) {
        return quizService.getQuestionsFromQuiz(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<QuizResponse> responses) {
        return quizService.calculateScore(id, responses);
    }
}
