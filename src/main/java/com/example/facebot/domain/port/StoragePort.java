package com.example.facebot.domain.port;

public interface StoragePort {
    void save(String name, byte[] file);
}