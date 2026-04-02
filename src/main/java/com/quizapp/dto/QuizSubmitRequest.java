package com.quizapp.dto;

import lombok.Data;
import java.util.Map;

@Data
public class QuizSubmitRequest {
    // Mapping of question ID to selected answer
    private Map<Long, String> answers;
    private Long userId;
    private String category;
}
