package com.cleandrop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * ChatbotManageRequest DTO – Payload for admin to add or update a FAQ entry.
 */
@Data
public class ChatbotManageRequest {

    /** Optional: ID of existing FAQ to update (null = create new) */
    private Long chatbotId;

    /** The question / FAQ text */
    @NotBlank(message = "FAQ question is required")
    private String faq;

    /** The curated answer/response */
    @NotBlank(message = "FAQ response is required")
    private String response;

    /** Admin ID who is managing this FAQ */
    private Long adminId;
}
