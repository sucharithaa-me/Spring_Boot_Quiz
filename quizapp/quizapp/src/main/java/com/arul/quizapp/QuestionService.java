package com.arul.quizapp;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class QuestionService
{
    @Autowired
    Question_DAO obj;
    public List<Question> getAllQuestions()
    {
      return obj.findAll();
    }


    public ResponseEntity<List<Question>> getQuestionsByCategory(String category)
    {
        System.out.println("Category = " + category);

        return new ResponseEntity<>(
                obj.findByCategory(category),
                HttpStatus.ACCEPTED
        );
    }

    public void addQuestion(Question question)
    {
        obj.save(question);

    }

    public void deleteQuestionByid(int id)
    {
        obj.deleteById(id);

    }



}
