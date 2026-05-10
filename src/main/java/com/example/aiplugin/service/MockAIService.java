package com.example.aiplugin.service;

public class MockAIService implements AIService {

    @Override
    public String generateCommitMessage(String diff) {

        if (diff.contains("validation")) {
            return "Improve validation logic";
        }

        if (diff.contains("exception")) {
            return "Fix exception handling";
        }

        return "Update project files";
    }
}