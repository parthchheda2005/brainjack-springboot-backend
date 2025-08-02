package com.brainjack.demo.repository;

import com.brainjack.demo.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {

    List<Score> findTop100ByOrderByScoreDesc();
}
