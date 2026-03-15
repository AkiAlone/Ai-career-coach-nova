package com.aki.aicoach.dto;

import java.util.List;

public class InterviewSummaryRequest {

    private List<String> questions;
    private List<String> answers;

    public List<String> getQuestions() {
        return questions;
    }

    public void setQuestions(List<String> questions) {
        this.questions = questions;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public void setAnswers(List<String> answers) {
        this.answers = answers;
    }
}