package com.aki.aicoach.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewService {

    @Autowired
    NovaService novaService;

    public String generateInterviewSummary(List<String> questions, List<String> answers) {

        StringBuilder qaBlock = new StringBuilder();

        for (int i = 0; i < questions.size(); i++) {
            qaBlock.append("Question ").append(i + 1).append(": ").append(questions.get(i)).append("\n");
            qaBlock.append("Answer ").append(i + 1).append(": ").append(i < answers.size() ? answers.get(i) : "").append("\n\n");
        }

        String prompt = """
            You are an expert AI interview coach.

            Based on the following interview questions and candidate answers, generate a professional interview summary.

            Return the response in Markdown format with:
            1. Overall Score out of 10
            2. Strengths (bullet points)
            3. Areas to Improve (bullet points)
            4. Final Recommendation (2-3 lines)

            Interview Data:
            """ + qaBlock;

        try {
            return novaService.askNova(prompt);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
