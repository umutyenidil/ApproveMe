package com.umutyenidil.approveme.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "responses")
public class Response {

    @Id
    private String id;
    private String surveyId; // Hangi Survey’e ait
    private String userId;   // Opsiyonel, anonim olabilir
    private LocalDateTime createdAt;
    private List<Answer> answers;

    // Getters & Setters
}