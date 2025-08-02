package com.brainjack.demo.service;

import com.brainjack.demo.dto.TriviaResponseApi;
import com.brainjack.demo.model.Question;
import com.brainjack.demo.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class QuestionService {
    private QuestionRepository questionRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public QuestionService() {
    }

    public List<Question> fetchAndSaveQuestions() {
        String QUESTION_API_URL = "https://opentdb.com/api.php?amount=50&type=multiple";
        TriviaResponseApi response = restTemplate.getForObject(QUESTION_API_URL, TriviaResponseApi.class);

        if (response == null) throw new RuntimeException("Failed to get question from API");

        List<Question> questions = response.getResults();
        for (Question q : questions) {
            q.setQuestion(cleanHtml(q.getQuestion()));
            q.setCorrectAnswer(cleanHtml(q.getCorrectAnswer()));
        }

        return questionRepository.saveAll(questions);
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    private String cleanHtml(String input) {
        return input.replace("&#039;", "'").replace("&quot;", "\"");
    }
}
