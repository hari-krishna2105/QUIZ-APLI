package com.quizapp.service;

import com.quizapp.dto.QuizSubmitRequest;
import com.quizapp.model.Question;
import com.quizapp.model.Result;
import com.quizapp.repository.QuestionRepository;
import com.quizapp.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ResultRepository resultRepository;

    public List<Question> getQuestionsByCategory(String category) {
        List<Question> questions;
        if (category == null || category.isEmpty() || category.equalsIgnoreCase("all")) {
            questions = questionRepository.findAll();
        } else {
            questions = questionRepository.findByCategory(category);
        }
        Collections.shuffle(questions);
        return questions;
    }

    public Result submitQuiz(QuizSubmitRequest request) {
        int score = 0;
        int totalQuestions = request.getAnswers().size();

        for (Map.Entry<Long, String> entry : request.getAnswers().entrySet()) {
            Optional<Question> qOpt = questionRepository.findById(entry.getKey());
            if (qOpt.isPresent()) {
                Question q = qOpt.get();
                if (q.getCorrectAnswer().equals(entry.getValue())) {
                    score++;
                }
            }
        }

        Result result = new Result();
        result.setUserId(request.getUserId());
        result.setScore(score);
        result.setTotalQuestions(totalQuestions);
        result.setCategory(request.getCategory() != null ? request.getCategory() : "General");
        
        return resultRepository.save(result);
    }
    
    public List<Result> getLeaderboard() {
        return resultRepository.findTop10ByOrderByScoreDesc();
    }
    
    public List<Result> getUserResults(Long userId) {
        return resultRepository.findByUserIdOrderByDateDesc(userId);
    }
}
