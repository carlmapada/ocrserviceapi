package com.tropisure.ocr.service;

import com.tropisure.ocr.dto.DocumentEvent;
import com.tropisure.ocr.dto.DocumentEventType;
import org.springframework.stereotype.Service;

@Service
public class OCRService {

    public void process(DocumentEvent event) {
        if (event.getEventType() != DocumentEventType.DOCUMENT_UPLOADED) return;

        System.out.println("[OCR Service] Processing documentId: " + event.getDocumentId());
        // Add OCR logic here
    }
}
