package com.arul.quizapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class question_handler
{
    @Autowired
    QuestionService questionservice;
    @GetMapping("allQuestion")
    public List<Question> getAllQuestions() {
        return questionservice.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category)
    {
        return questionservice.getQuestionsByCategory(category);
    }


    @PostMapping("add")
    public String addQuestion(@RequestBody Question question)
    {
        System.out.println(question);
         questionservice.addQuestion(question);
         return "BOOYAH";
    }


    @PostMapping("delete/{id}")
    public String addQuestion(@PathVariable int id)
    {
         questionservice.deleteQuestionByid(id);
         return "Deleted!!!";
    }



    }

