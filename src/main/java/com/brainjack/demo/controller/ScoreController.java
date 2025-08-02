package com.brainjack.demo.controller;

import com.brainjack.demo.dto.ApiResponse;
import com.brainjack.demo.dto.ScoreRequest;
import com.brainjack.demo.dto.ScoreResponse;
import com.brainjack.demo.model.Score;
import com.brainjack.demo.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/score/v1")
public class ScoreController {

    private ScoreRepository scoreRepository;

    @Autowired
    public ScoreController(ScoreRepository scoreRepository) {
        this.scoreRepository = scoreRepository;
    }

    @GetMapping("/getTopScores")
    public ResponseEntity<ApiResponse> getTopScores() {
        List<Score> topScores = scoreRepository.findTop100ByOrderByScoreDesc();
        return ResponseEntity.ok(new ApiResponse("success", topScores));
    }

    @PostMapping("/storeScore")
    public ResponseEntity<ApiResponse> score(@RequestBody ScoreRequest scoreRequest) {
        Score s = new Score(scoreRequest.getScore(), scoreRequest.getName());
        scoreRepository.save(s);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("success",
                        new ScoreResponse(scoreRequest.getName(), scoreRequest.getScore())));
    }

}
