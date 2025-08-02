package com.brainjack.demo.dto;

public class ScoreResponse {
    String name;
    Long score;

    public ScoreResponse(String name, Long score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getScore() {
        return score;
    }

    public void setScore(Long score) {
        this.score = score;
    }
}

