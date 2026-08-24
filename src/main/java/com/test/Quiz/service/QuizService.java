package com.test.Quiz.service;

import com.test.Quiz.dao.QuestionDao;
import com.test.Quiz.dao.QuizDao;
import com.test.Quiz.model.Question;
import com.test.Quiz.model.Quiz;
import com.test.Quiz.model.QustionWrapper;
import com.test.Quiz.model.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuizService {
    private final QuizDao quizDao;
    private final QuestionDao questionDao;


    public ResponseEntity<String> create(String category, int numQ, String title) {

        Quiz q = new Quiz();
        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);
        q.setTitle(title);
        q.setQuestions(questions);

        quizDao.save(q);

        return new ResponseEntity<>("Success" , HttpStatus.CREATED);
    }

    public ResponseEntity<List<QustionWrapper>> getQuizQuestions(int id) {

        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionsFromDb = quiz.get().getQuestions();
        List<QustionWrapper> questionsForUser = new ArrayList<>();

        for (Question q : questionsFromDb){
            QustionWrapper wrapper = new QustionWrapper(q.getId(), q.getQuestionTitle(),q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUser.add(wrapper);
        }
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);

    }

    public ResponseEntity<Integer> submitQuizQuestions(int id, List<Response> responses) {

        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questions = quiz.get().getQuestions();

        List<Response> rigthAnswers = new ArrayList<>();

        int right =0;
        int i=0;
        for(Response response : responses){
            if(response.getResponse().equalsIgnoreCase(questions.get(i).getRigthAnswer())){
                rigthAnswers.add(response);
                right ++;
            }
            i++;
        }

        return new ResponseEntity(rigthAnswers , HttpStatus.OK);
    }
}
