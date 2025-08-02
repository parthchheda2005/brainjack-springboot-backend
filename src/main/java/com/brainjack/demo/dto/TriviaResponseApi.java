package com.brainjack.demo.dto;

import com.brainjack.demo.model.Question;

import java.util.List;

public class TriviaResponseApi {
    private int response_code;
    private List<Question> results;

    public List<Question> getResults() {
        return results;
    }

    public void setResults(List<Question> results) {
        this.results = results;
    }

}
