package com.piyush.question_service.service;
import com.piyush.question_service.entity.QuestionWrapper;
import com.piyush.question_service.entity.Questions;
import com.piyush.question_service.entity.Response;
import com.piyush.question_service.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;

    public ResponseEntity<List<Questions>>  getAllQuestions() {
        return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK) ;
    }

    public ResponseEntity<String> addQuestion(List<Questions> questions) {
        try{
            for(Questions q1 : questions){
                questionRepo.save(q1);
            }
            return new ResponseEntity<>("Question Added",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Questions> updateQuestion(int id, Questions questions) {

        try{
            Questions oldQue = questionRepo.findById(id).orElse(null);
            if(questions != null){
                oldQue.setQuestion(questions.getQuestion());
                oldQue.setCategory(questions.getCategory());
                oldQue.setDifficultyLevel(questions.getDifficultyLevel());
                oldQue.setRightAnswer(questions.getRightAnswer());
                oldQue.setOption1(questions.getOption1());
                oldQue.setOption2(questions.getOption2());
                oldQue.setOption3(questions.getOption3());
                oldQue.setOption4(questions.getOption4());
                questionRepo.save(oldQue);
            }
            return new ResponseEntity<>(oldQue,HttpStatus.CREATED) ;
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }

    }

    public ResponseEntity<?> deleteQuestion(int id) {

        Questions que = questionRepo.findById(id).orElse(null);
        questionRepo.delete(que);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }


    public ResponseEntity<List<Questions>> getQuestionsByCategory(String category) {
       return new ResponseEntity<>(questionRepo.findByCategory(category),HttpStatus.OK);
    }

    public ResponseEntity<List<Integer>> generateQuiz(String category, int noOfQuestion) {
       List<Integer> questionIds =  questionRepo.findRandomQuestionByCategory(category,noOfQuestion);
       return new ResponseEntity<>(questionIds,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(List<Integer> questionIds) {
        List<Questions> questionList = new ArrayList<>();
        List<QuestionWrapper> wrapperList = new ArrayList<>();

        for(Integer i : questionIds){
            questionList.add(questionRepo.findById(i).get());
        }

        for(Questions questions : questionList){
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(questions.getId());
            wrapper.setQuestion(questions.getQuestion());
            wrapper.setOption1(questions.getOption1());
            wrapper.setOption2(questions.getOption2());
            wrapper.setOption3(questions.getOption3());
            wrapper.setOption4(questions.getOption4());
            //System.out.println(wrapper);
            wrapperList.add(wrapper);
        }
        return new ResponseEntity<>(wrapperList,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(List<Response> responses) {
        int right = 0;

        for(Response res : responses){
          Questions questions = questionRepo.findById(res.getId()).get();
          if(res.getResponse().equals(questions.getRightAnswer())){
              right++;
          }

        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
