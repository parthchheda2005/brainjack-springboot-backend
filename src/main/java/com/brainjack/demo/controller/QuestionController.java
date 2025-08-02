package com.brainjack.demo.controller;

import com.brainjack.demo.dto.ApiResponse;
import com.brainjack.demo.model.Question;
import com.brainjack.demo.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/questions/v1")
public class QuestionController {

    private QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/addQuestions")
    public ResponseEntity<ApiResponse> addQuestions() {
        List<Question> questions = questionService.fetchAndSaveQuestions();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("success", questions));
    }

    @GetMapping("/getAllQuestions")
    public ResponseEntity<ApiResponse> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(new ApiResponse("success", questions));
    }


}
