package com.example.facebot.api.controller;

import com.example.facebot.application.service.FaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/face")
public class FaceController {

    private final FaceService service;

    public FaceController(FaceService service) {
        this.service = service;
    }

    @PostMapping("/detect")
    public ResponseEntity<String> detect(@RequestParam MultipartFile image) {
        return ResponseEntity.ok(service.process(image));
    }
}