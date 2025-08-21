package com.ddg.QuizApp.service;

import com.ddg.QuizApp.model.Question;
import com.ddg.QuizApp.model.Quiz;
import com.ddg.QuizApp.repo.QuestionRepo;
import com.ddg.QuizApp.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuestionRepo questionRepo;


    public ResponseEntity<String> addQuiz(String category, int noOfQuestions, String title) {
        try {
            List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, noOfQuestions);
            if (questions.isEmpty()) {
                throw new Exception("No questions found for category: " + category);
            } else if (questions.size() != noOfQuestions) {
                throw new Exception("Not enough questions found for category: " + category);
            }
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);
            quizRepo.save(quiz);
            return new ResponseEntity<>("Quiz Added Successfully", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage() +" Failed to Add Quiz", HttpStatus.BAD_REQUEST);
        }
    }
}
