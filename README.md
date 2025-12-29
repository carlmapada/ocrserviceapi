# OCR Service API

This service handles OCR processing for documents uploaded to S3. It listens for document events via **AWS SQS** (or Kafka, kept for reference) and triggers OCR processing for relevant documents.

## Features

- Consumes document upload events from SQS.
- Processes OCR for supported document types (e.g., CE certificates, EO certificates).
- Publishes OCR completion events (optional, for downstream services).
- Supports both AWS SQS/SNS and Kafka (for reference).

## Technology Stack

- Java 21 (Corretto)
- Spring Boot 3.x
- Spring Cloud AWS (SQS/SNS integration)
- AWS SDK v2
- Jackson for JSON serialization/deserialization
- Lombok

## Configuration

Configuration is handled via `application.yml`:

```yaml
aws:
  region: us-east-1
  s3:
    bucket-name: your-bucket
    upload-expiry-minutes: 15
  sns:
    documents-events-arn: arn:aws:sns:us-east-1:xxxx:documents-events-topic
  sqs:
    ocr-queue-url: https://sqs.us-east-1.amazonaws.com/xxxx/ocr-queue
