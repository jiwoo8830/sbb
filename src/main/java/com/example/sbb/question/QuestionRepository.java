package com.example.sbb.question;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface QuestionRepository extends JpaRepository<Question, Integer> {
    //자동 생성됨!
    Question findBySubject(String sb);

    List<Question> getList();
}
