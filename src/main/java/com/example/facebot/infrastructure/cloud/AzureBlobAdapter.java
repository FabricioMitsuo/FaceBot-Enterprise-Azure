package com.example.facebot.infrastructure.cloud;

import com.azure.storage.blob.*;
import com.example.facebot.domain.port.StoragePort;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

@Service
public class AzureBlobAdapter implements StoragePort {

    private final BlobContainerClient container = new BlobContainerClientBuilder()
        .connectionString(System.getenv("AZURE_STORAGE_CONNECTION_STRING"))
        .containerName("faces")
        .buildClient();

    public void save(String name, byte[] file) {
        container.getBlobClient(name)
            .upload(new ByteArrayInputStream(file), file.length, true);
    }
}