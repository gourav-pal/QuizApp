package com.Gourav.quiz.service;

import com.Gourav.quiz.dao.QuestionDao;
import com.Gourav.quiz.dao.Quizdao;
import com.Gourav.quiz.model.Question;
import com.Gourav.quiz.model.QuestionWrapper;
import com.Gourav.quiz.model.Quiz;
import com.Gourav.quiz.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
     Quizdao quizdao;

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question>questions=questionDao.findRandomQuestionsByCategory(category, numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizdao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>>getQuizQuestions(Integer id){
        Optional<Quiz>quiz=quizdao.findById(id);
        List<Question>QuestionFromDB=quiz.get().getQuestions();
        List<QuestionWrapper>questionForUser=new ArrayList<>();
        for(Question q:QuestionFromDB){
           QuestionWrapper qp=new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
           questionForUser.add(qp);
        }
        return new ResponseEntity<>(questionForUser, HttpStatus.CREATED);
    }

    public ResponseEntity<Integer> calculate(Integer id, List<Response> responses) {
        Quiz quiz=quizdao.findById(id).get();
        List<Question>questions=quiz.getQuestions();
        int right=0;
        int i=0;
        for(Response response:responses){
            if(response.getResponse().equals(questions.get(i).getRightAnswer()))
                    right++;

            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
