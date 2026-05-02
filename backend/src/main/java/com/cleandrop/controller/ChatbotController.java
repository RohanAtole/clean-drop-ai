package com.cleandrop.controller;

import com.cleandrop.dto.ChatbotManageRequest;
import com.cleandrop.dto.ChatbotRequest;
import com.cleandrop.model.Chatbot;
import com.cleandrop.service.ChatbotService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * ChatbotController – REST endpoints for the AI chatbot module.
 *
 * POST /api/chatbot/ask        – Customer asks a question (public)
 * GET  /api/chatbot/faqs       – Get all FAQs (Admin)
 * POST /api/chatbot/manage     – Admin adds/updates an FAQ (Admin)
 * DELETE /api/chatbot/{id}     – Admin deletes an FAQ (Admin)
 */
@RestController
@RequestMapping("/api/chatbot")
@CrossOrigin(origins = "*")
public class ChatbotController {

    @Autowired
    private ChatbotService chatbotService;

    /** Customer asks the chatbot a question; returns the best-matching FAQ response */
    @PostMapping("/ask")
    public ResponseEntity<Map<String, String>> ask(@Valid @RequestBody ChatbotRequest request) {
        String response = chatbotService.askQuestion(request);
        return ResponseEntity.ok(Map.of("response", response));
    }

    /** Retrieve all FAQ entries (Admin) */
    @GetMapping("/faqs")
    public ResponseEntity<List<Chatbot>> getAllFaqs() {
        return ResponseEntity.ok(chatbotService.getAllFaqs());
    }

    /** Admin adds a new FAQ or updates an existing one */
    @PostMapping("/manage")
    public ResponseEntity<Chatbot> manageFaq(@Valid @RequestBody ChatbotManageRequest request) {
        return ResponseEntity.ok(chatbotService.manageFaq(request));
    }

    /** Admin deletes an FAQ by ID */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteFaq(@PathVariable Long id) {
        chatbotService.deleteFaq(id);
        return ResponseEntity.ok(Map.of("message", "FAQ deleted successfully"));
    }
}
