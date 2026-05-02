package com.cleandrop.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Chatbot Entity – Stores FAQ entries and their responses.
 * An admin can create/edit FAQs; a customer context can optionally be linked.
 * Maps to the `chatbot` table in MySQL.
 */
@Entity
@Table(name = "chatbot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chatbot {

    /** Primary key – auto-generated chatbot FAQ ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "chatbot_id")
    private Long chatbotId;

    /** Admin who created/owns this FAQ entry (optional) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "a_id")
    private Admin admin;

    /** Customer linked to a specific FAQ interaction (optional) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_id")
    private Customer customer;

    /** The frequently asked question */
    @Column(name = "faq", nullable = false, columnDefinition = "TEXT")
    private String faq;

    /** The curated answer/response for this question */
    @Column(name = "response", nullable = false, columnDefinition = "TEXT")
    private String response;
}
