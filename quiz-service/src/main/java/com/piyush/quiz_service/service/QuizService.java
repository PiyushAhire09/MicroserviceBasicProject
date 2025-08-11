package com.piyush.quiz_service.service;

import com.piyush.quiz_service.entity.QuestionWrapper;
import com.piyush.quiz_service.entity.Quiz;
import com.piyush.quiz_service.entity.Response;
import com.piyush.quiz_service.fiegn.QuizInterface;
import com.piyush.quiz_service.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuizInterface quizInterface;

    // first find questions and then put in Quiz
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try{
           // System.out.println("ndmcbsdjb : "+category +"  "+ numQ);
            List<Integer> questionIds = quizInterface.generateQuiz(category, numQ).getBody();
//            System.out.println(questionIds);
//            for(Integer id : questionIds){
//                System.out.println("IDS'S : "+ id);
//            }
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionIds(questionIds);
            quizRepository.save(quiz);
            return new ResponseEntity<>("Created",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    //get Questions from DB and Convert them to Wrapper/DTO for not to return answers as well
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        try{

            Quiz quiz = quizRepository.findById(id).get();
            List<Integer> questionIds = quiz.getQuestionIds();

            ResponseEntity<List<QuestionWrapper>> quizQuestions = quizInterface.getQuizQuestions(questionIds);
            return quizQuestions;
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Integer> calculateScore(int id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.calculateScore(responses);
        return score;
    }
}
