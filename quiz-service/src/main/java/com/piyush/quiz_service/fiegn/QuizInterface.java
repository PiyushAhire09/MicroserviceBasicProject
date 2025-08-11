package com.piyush.quiz_service.fiegn;


import com.piyush.quiz_service.entity.QuestionWrapper;
import com.piyush.quiz_service.entity.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="QUESTION-SERVICE")
public interface QuizInterface {

    // genearate quiz
    @GetMapping("/questions/generate")
    public ResponseEntity<List<Integer>> generateQuiz(@RequestParam("category") String category,
                                                      @RequestParam("NoOfQuestion") int NoOfQuestion);

    // get questions
    // ids => iterate => get single Id => get question =>add in question list => return
    @PostMapping("/questions/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@RequestBody List<Integer> questionIds);

    //get score
    @PostMapping("/questions/score")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response> responses);
}
