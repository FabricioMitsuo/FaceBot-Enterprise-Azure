package com.example.facebot.application.service;

import com.example.facebot.domain.port.FaceRecognitionPort;
import com.example.facebot.domain.port.StoragePort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FaceService {

    private final FaceRecognitionPort ai;
    private final StoragePort storage;

    public FaceService(FaceRecognitionPort ai, StoragePort storage) {
        this.ai = ai;
        this.storage = storage;
    }

    public String process(MultipartFile file) {
        try {
            storage.save(file.getOriginalFilename(), file.getBytes());
            return ai.detect(file.getBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}