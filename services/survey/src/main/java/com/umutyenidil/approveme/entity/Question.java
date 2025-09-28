package com.umutyenidil.approveme.entity;

public class Question {

    private String questionId;
    private String text;
    private String type; // TEXT, MULTIPLE_CHOICE, etc.
    private boolean required;
    private int order;

    private List<Option> options;

    // Getters & Setters
}