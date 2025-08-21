package com.ddg.QuizApp.repo;

import com.ddg.QuizApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);

    @Query("SELECT q FROM Question q WHERE q.category = ?1 ORDER BY RAND() LIMIT ?2")
    List<Question> findRandomQuestionsByCategory(String category, int noOfQuestions);
}
