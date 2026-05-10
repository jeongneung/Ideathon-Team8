package com.likelion.ideathonteam8.domain.ai.controller;

import com.likelion.ideathonteam8.domain.ai.dto.AiRequest;
import com.likelion.ideathonteam8.domain.ai.dto.AiResponse;
import com.likelion.ideathonteam8.domain.ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/ask")
    public ResponseEntity<AiResponse> ask(@RequestBody AiRequest request) {
        AiResponse response = aiService.ask(request);
        return ResponseEntity.ok(response);
    }
}