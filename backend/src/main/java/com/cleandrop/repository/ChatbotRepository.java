package com.cleandrop.repository;

import com.cleandrop.model.Chatbot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * ChatbotRepository – Spring Data JPA repository for Chatbot FAQ entries.
 */
@Repository
public interface ChatbotRepository extends JpaRepository<Chatbot, Long> {

    /** Find FAQs where the question contains a keyword (case-insensitive) for matching */
    List<Chatbot> findByFaqContainingIgnoreCase(String keyword);
}
