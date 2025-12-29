package com.tropisure.ocr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tropisure.ocr.dto.DocumentEvent;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OCRQueueListener {

    private final ObjectMapper objectMapper;
    private final OCRService ocrService;

    @SqsListener("ocr-queue")
    public void handleMessage(String message) {
        try {
            DocumentEvent event = objectMapper.readValue(message, DocumentEvent.class);
            ocrService.process(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
