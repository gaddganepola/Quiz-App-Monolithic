package com.ddg.QuizApp.service;

import com.ddg.QuizApp.model.Question;
import com.ddg.QuizApp.model.QuestionWrapper;
import com.ddg.QuizApp.model.Quiz;
import com.ddg.QuizApp.model.QuizResponse;
import com.ddg.QuizApp.repo.QuestionRepo;
import com.ddg.QuizApp.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public ResponseEntity<Quiz> getQuiz(int id) {
        try {
            Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
            return new ResponseEntity<>(quiz, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new Quiz(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromQuiz(int id) {
        try {
            Optional<Quiz> quiz = quizRepo.findById(id);
            if (quiz.isEmpty()) {
                throw new RuntimeException("Quiz not found");
            }
            List<Question> questionsFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionsForUser = new ArrayList<>();
            for (Question question : questionsFromDB) {
                QuestionWrapper questionWrapper = new QuestionWrapper(question.getId(), question.getQuestionTitle(), question.getOption1(), question.getOption2(), question.getOption3(), question.getOption4());
                questionsForUser.add(questionWrapper);
            }
            return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Integer> calculateScore(int id, List<QuizResponse> responses) {
        try {
            int score = 0;
            Optional<Quiz> quiz = quizRepo.findById(id);
            if (quiz.isEmpty()) {
                throw new RuntimeException("Quiz not found");
            }
            List<Question> questionsFromDB = quiz.get().getQuestions();
            for (int i = 0; i < responses.size(); i++) {
                if (responses.get(i).getUserAnswer().equals(questionsFromDB.get(i).getRightAnswer())) {
                    score++;
                }
            }
            return new ResponseEntity<>(score, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(0, HttpStatus.BAD_REQUEST);
        }
    }
}
