package com.piyush.question_service.repository;

import com.piyush.question_service.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Questions,Integer> {

    public List<Questions> findByCategory(String category);


    @Query(value = "SELECT temp.id FROM (SELECT q.id FROM questions q"
    + " WHERE q.category = :category ORDER BY RAND() LIMIT :numQ ) AS temp"
    + " ORDER BY temp.id ", nativeQuery = true)
    List<Integer> findRandomQuestionByCategory(@Param("category") String category, @Param("numQ") int numQ);


}
