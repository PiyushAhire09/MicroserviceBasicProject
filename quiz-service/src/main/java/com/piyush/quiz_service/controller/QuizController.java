package com.piyush.quiz_service.controller;

import com.piyush.quiz_service.entity.QuestionWrapper;
import com.piyush.quiz_service.entity.QuizDto;
import com.piyush.quiz_service.entity.Response;
import com.piyush.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){
         return quizService.createQuiz(quizDto.getCategoryName(), quizDto.getNoOfQuestions(),quizDto.getTitle());
    }

    // to get Quiz by id and Main thing Only bQuiz Question and its 4 option not whole Quiz entity
    @PostMapping("/getQuiz/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable int id){
      return quizService.getQuizQuestions(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitResponse(@PathVariable int id,@RequestBody List<Response> responses){
        return quizService.calculateScore(id,responses);
    }
}
