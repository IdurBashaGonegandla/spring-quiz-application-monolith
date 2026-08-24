package com.test.Quiz.service;

import com.test.Quiz.dao.QuestionDao;
import com.test.Quiz.model.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {

        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Question> addQuestion(Question question) {


//        Question q = new Question();
//            q.setId( question.getId());
//            q.setOption1(question.getOption1());
//            q.setOption2(question.getOption2());
//            q.setOption3(question.getOption3());
//            q.setOption4(question.getOption4());
//            q.setQuestionTitle(question.getQuestionTitle());
//            q.setDifficultylevel(question.getDifficultylevel());
//            q.setCategory(question.getCategory());
//            q.setRigthAnswer(question.getRigthAnswer());
//
//         return questionDao.save(q);

        try {
            return new ResponseEntity<>(questionDao.save(question), HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {

        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }
}
