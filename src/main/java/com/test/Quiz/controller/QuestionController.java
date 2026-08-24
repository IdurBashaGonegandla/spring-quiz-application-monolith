package com.test.Quiz.controller;

import com.test.Quiz.model.Question;
import com.test.Quiz.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping("getAll")
    public ResponseEntity<List<Question>> getAllQuestions() {

        return questionService.getAllQuestions();

    }

    @GetMapping("getQuestions/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);


    }

    @PostMapping("addAll")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {

        return questionService.addQuestion(question);

    }
}
