package com.arul.quizapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Question_DAO extends JpaRepository<Question,Integer>
{
     List<Question> findByCategory(String category);
     List<Question> findRandomQuestionsByCategory(String category,int numQ);
}
