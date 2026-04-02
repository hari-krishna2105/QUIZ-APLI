package com.quizapp.controller;

import com.quizapp.dto.QuizSubmitRequest;
import com.quizapp.model.Question;
import com.quizapp.model.Result;
import com.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin("*")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/start")
    public ResponseEntity<List<Question>> startQuiz(@RequestParam(required = false, defaultValue = "all") String category) {
        // Only return questions, but hiding correct answers would be ideal for production
        // For simple project, returning full question
        return ResponseEntity.ok(quizService.getQuestionsByCategory(category));
    }

    @PostMapping("/submit")
    public ResponseEntity<Result> submitQuiz(@RequestBody QuizSubmitRequest request) {
        return ResponseEntity.ok(quizService.submitQuiz(request));
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<List<Result>> getLeaderboard() {
        return ResponseEntity.ok(quizService.getLeaderboard());
    }

    @GetMapping("/results/{userId}")
    public ResponseEntity<List<Result>> getUserResults(@PathVariable Long userId) {
        return ResponseEntity.ok(quizService.getUserResults(userId));
    }
}
