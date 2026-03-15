package com.aki.aicoach.model;

public class CareerPlanRequest {

    private String experience;
    private String targetRole;
    private String targetCompany;
    private String techStack;

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }

    public String getTargetCompany() { return targetCompany; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }

    public String getTechStack() { return techStack; }
    public void setTechStack(String techStack) { this.techStack = techStack; }
}