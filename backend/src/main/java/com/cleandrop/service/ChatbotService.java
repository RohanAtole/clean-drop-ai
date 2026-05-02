package com.cleandrop.service;

import com.cleandrop.dto.ChatbotManageRequest;
import com.cleandrop.dto.ChatbotRequest;
import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Admin;
import com.cleandrop.model.Chatbot;
import com.cleandrop.repository.AdminRepository;
import com.cleandrop.repository.ChatbotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ChatbotService – Provides FAQ-based chatbot functionality.
 * Searches the chatbot table for the closest matching FAQ and returns the response.
 * Admins can add or edit FAQ entries.
 */
@Service
public class ChatbotService {

    @Autowired
    private ChatbotRepository chatbotRepository;

    @Autowired
    private AdminRepository adminRepository;

    /**
     * Match the customer's question against the FAQ database and return a response.
     * Uses keyword-based search; returns a default message if no match is found.
     *
     * @param request the chatbot question payload
     * @return a matched or default response string
     */
    public String askQuestion(ChatbotRequest request) {
        String question = request.getQuestion().toLowerCase().trim();

        if (question.equals("hi") || question.equals("hello") || question.equals("hey")) {
            return "Hello! How can I help you with your CleanDrop water purifier today?";
        }

        // Split the question into keywords and search for each
        String[] keywords = question.split("\\s+");
        for (String keyword : keywords) {
            if (keyword.length() >= 2) { // Skip very short words, but allow 2-letter words
                List<Chatbot> matches = chatbotRepository.findByFaqContainingIgnoreCase(keyword);
                if (!matches.isEmpty()) {
                    return matches.get(0).getResponse();
                }
            }
        }

        return "I'm sorry, I don't have an answer for that. Please contact our support team at support@cleandrop.com for assistance.";
    }

    /**
     * Retrieve all FAQ entries (for admin management view).
     *
     * @return list of all Chatbot FAQ entries
     */
    public List<Chatbot> getAllFaqs() {
        return chatbotRepository.findAll();
    }

    /**
     * Add a new FAQ entry or update an existing one (Admin only).
     *
     * @param request the FAQ management payload
     * @return the saved Chatbot entity
     */
    public Chatbot manageFaq(ChatbotManageRequest request) {
        Chatbot chatbot;

        if (request.getChatbotId() != null) {
            // Update existing FAQ
            chatbot = chatbotRepository.findById(request.getChatbotId())
                    .orElseThrow(() -> new ResourceNotFoundException("FAQ not found with ID: " + request.getChatbotId()));
        } else {
            // Create new FAQ
            chatbot = new Chatbot();
        }

        chatbot.setFaq(request.getFaq());
        chatbot.setResponse(request.getResponse());

        // Link to admin if provided
        if (request.getAdminId() != null) {
            Admin admin = adminRepository.findById(request.getAdminId())
                    .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + request.getAdminId()));
            chatbot.setAdmin(admin);
        }

        return chatbotRepository.save(chatbot);
    }

    /**
     * Delete a FAQ entry by ID (Admin only).
     *
     * @param faqId the FAQ's primary key
     */
    public void deleteFaq(Long faqId) {
        Chatbot chatbot = chatbotRepository.findById(faqId)
                .orElseThrow(() -> new ResourceNotFoundException("FAQ not found with ID: " + faqId));
        chatbotRepository.delete(chatbot);
    }
}
