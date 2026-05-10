package com.example.aiplugin.action;

import com.example.aiplugin.service.MockAIService;
import com.example.aiplugin.util.GitDiffUtil;

public class GenerateCommitMessageAction {

    public static void main(String[] args) {

        String diffSummary = GitDiffUtil.getDiffSummary();

        MockAIService aiService = new MockAIService();

        String commitMessage =
                aiService.generateCommitMessage(diffSummary);

        System.out.println("Generated commit message:");
        System.out.println(commitMessage);
    }
}