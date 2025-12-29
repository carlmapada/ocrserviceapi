package com.tropisure.ocr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tropisure.ocr.dto.DocumentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OCRConsumerService {

    private final ObjectMapper objectMapper;
    private final OCRService ocrService;

//    @KafkaListener(topics = "ocr-trigger-topic", groupId = "ocr-consumer-group")
//    public void consume(String documentId) {
//        System.out.println("[OCR Consumer] Received documentId: " + documentId);
//        // TODO: call your OCR processing service here
//    }

    @KafkaListener(topics = "ocr-trigger-topic", groupId = "ocr-consumer-group")
    public void consume(String message) {
        try {
            DocumentEvent event = objectMapper.readValue(message, DocumentEvent.class);
            ocrService.process(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
