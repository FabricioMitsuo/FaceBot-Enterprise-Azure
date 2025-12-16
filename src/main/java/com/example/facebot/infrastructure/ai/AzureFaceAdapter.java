package com.example.facebot.infrastructure.ai;

import com.example.facebot.domain.port.FaceRecognitionPort;
import com.azure.ai.vision.face.*;
import com.azure.core.credential.AzureKeyCredential;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

@Service
public class AzureFaceAdapter implements FaceRecognitionPort {

    private final FaceClient client = new FaceClientBuilder()
        .endpoint(System.getenv("AZURE_FACE_ENDPOINT"))
        .credential(new AzureKeyCredential(System.getenv("AZURE_FACE_KEY")))
        .buildClient();

    public String detect(byte[] image) {
        return client.detectWithStream(
            new ByteArrayInputStream(image),
            FaceDetectionModel.DETECTION_03,
            FaceRecognitionModel.RECOGNITION_04,
            false
        ).get(0).getFaceId().toString();
    }
}