package com.ddg.QuizApp.repo;

import com.ddg.QuizApp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

public interface QuizRepo extends JpaRepository<Quiz, Integer> {
}
