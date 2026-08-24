package com.test.Quiz.controller;

import com.test.Quiz.model.QustionWrapper;
import com.test.Quiz.model.Response;
import com.test.Quiz.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> create(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {
        return quizService.create(category, numQ, title);
    }
    @GetMapping("get/{id}")
    public ResponseEntity<List<QustionWrapper>> getQuizQuestions(@PathVariable int id){
        return quizService.getQuizQuestions(id);
    }

    @GetMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuizQuestions(@PathVariable int id, @RequestBody List<Response> responses){
        return quizService.submitQuizQuestions(id, responses);
    }

}
