package com.Gourav.quiz.dao;

import com.Gourav.quiz.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Quizdao extends JpaRepository<Quiz, Integer> {

}
