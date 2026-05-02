package com.cleandrop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * ChatbotRequest DTO – Payload for a customer asking the chatbot a question.
 */
@Data
public class ChatbotRequest {

    /** The question text submitted by the customer */
    @NotBlank(message = "Question is required")
    private String question;

    /** Optional customer ID for context-aware responses */
    private Long customerId;
}
