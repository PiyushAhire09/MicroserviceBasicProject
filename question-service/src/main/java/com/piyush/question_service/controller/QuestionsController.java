package com.piyush.question_service.controller;

import com.piyush.question_service.entity.QuestionWrapper;
import com.piyush.question_service.entity.Questions;
import com.piyush.question_service.entity.Response;
import com.piyush.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/questions")
public class QuestionsController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/get-all-question")
    public ResponseEntity<List<Questions>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    // get by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Questions>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }


    @PostMapping("/add-question")
    public ResponseEntity<String> addQuestion(@RequestBody List<Questions> questions){
        return  questionService.addQuestion(questions);
    }

    @PutMapping("/update-question/{id}")
    public ResponseEntity<Questions> updateQuestion(@PathVariable int id , @RequestBody Questions questions){
      return  questionService.updateQuestion(id,questions);
    }

    @DeleteMapping("/delete-question/{id}")
    public ResponseEntity<?> deleteQuestion(@PathVariable int id){
        return questionService.deleteQuestion(id);
    }

    // genearate quiz
    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> generateQuiz(@RequestParam("category") String category, @RequestParam("NoOfQuestion") int NoOfQuestion){
       return  questionService.generateQuiz(category,NoOfQuestion);
    }

    // get questions
    // ids => iterate => get single Id => get question =>add in question list => return
    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@RequestBody List<Integer> questionIds){
        return questionService.getQuizQuestions(questionIds);
    }

    //get score
    @PostMapping("/score")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response> responses){
       return  questionService.calculateScore(responses);
    }

}
