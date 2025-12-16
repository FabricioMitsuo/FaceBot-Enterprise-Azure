package com.example.facebot.domain.port;

public interface FaceRecognitionPort {
    String detect(byte[] image);
}