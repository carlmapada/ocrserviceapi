package com.tropisure.ocr.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentEvent {
    private String documentId;
    private String agentId;
    private String s3Bucket;
    private String s3Key;
    private DocumentEventType eventType; // DOCUMENT_UPLOADED, OCR_COMPLETED
    private Instant timestamp;
}
