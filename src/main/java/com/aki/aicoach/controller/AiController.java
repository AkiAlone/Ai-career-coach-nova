package com.aki.aicoach.controller;

import com.aki.aicoach.dto.InterviewSummaryRequest;
import com.aki.aicoach.model.CareerPlanRequest;
import com.aki.aicoach.model.InterviewRequest;
import com.aki.aicoach.service.InterviewService;
import com.aki.aicoach.service.NovaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ai")
//@RequiredArgsConstructor
public class AiController {

    @Autowired
    NovaService novaService;

    @Autowired
    InterviewService interviewService;

    @PostMapping("/explain")
    public String explainTopic(@RequestBody Map<String,String> request) throws Exception {
        return novaService.askNova(
                "Explain the topic: " + request.get("topic") +
                        " in simple terms with examples and interview tips."
        );
    }

    @PostMapping("/quiz")
    public String generateQuiz(@RequestBody Map<String,String> request) throws Exception {

        String prompt = """
    Generate 5 technical interview questions about %s.

    Return response in JSON format:
    {
     "questions":[
      {"question":"", "difficulty":""}
     ]
    }
    """.formatted(request.get("topic"));

        return novaService.askNova(prompt);
    }

//    @PostMapping("/evaluate")
//    public String evaluateAnswer(@RequestBody Map<String,String> req) throws Exception {
//
//        String prompt = """
//    Evaluate the interview answer.
//
//    Question: %s
//    Answer: %s
//
//    Return JSON:
//    {
//     "score":1-10,
//     "strengths":"",
//     "improvements":"",
//     "correctAnswer":""
//    }
//    """.formatted(req.get("question"), req.get("answer"));
//
//        return novaService.askNova(prompt);
//    }

    // ----------------------------------------
    // Generate Mock Interview Questions
    // ----------------------------------------
    @PostMapping("/interview")
    public String generateInterview(@RequestBody InterviewRequest request) throws Exception {

        String prompt = """
        Act as a senior technical interviewer.

        Generate 5 interview questions for a %s with %s experience.

        Tech Stack: %s

        Return response in JSON format:
        {
          "questions":[
            {"question":"", "topic":""}
          ]
        }
        """.formatted(
                request.getRole(),
                request.getExperience(),
                request.getTechStack()
        );

        return novaService.askNova(prompt);
    }


    // ----------------------------------------
    // AI Career Planning Agent
    // ----------------------------------------
    @PostMapping("/career-plan")
    public String generateCareerPlan(@RequestBody CareerPlanRequest request) throws Exception {

        String prompt = """
Generate a 30-day career preparation plan for:
Target Role: %s
Target Company: %s
Experience: %s
Tech Stack: %s

IMPORTANT:
- Return ONLY valid JSON
- No explanation text
- No markdown
- No ```json
- Use this exact structure:

{
  "week1": ["Day 1: ...", "Day 2: ...", "Day 3: ...", "Day 4: ...", "Day 5: ...", "Day 6: ...", "Day 7: ..."],
  "week2": ["Day 8: ...", "Day 9: ...", "Day 10: ...", "Day 11: ...", "Day 12: ...", "Day 13: ...", "Day 14: ..."],
  "week3": ["Day 15: ...", "Day 16: ...", "Day 17: ...", "Day 18: ...", "Day 19: ...", "Day 20: ...", "Day 21: ..."],
  "week4": ["Day 22: ...", "Day 23: ...", "Day 24: ...", "Day 25: ...", "Day 26: ...", "Day 27: ...", "Day 28: ..."],
  "extraDays": ["Day 29: ...", "Day 30: ..."]
}
""".formatted(request.getTargetRole(), request.getTargetCompany(), request.getExperience(), request.getTechStack());

        return novaService.askNova(prompt);
    }

    @PostMapping("/evaluate-answer")
    public String evaluateAnswer(@RequestBody Map<String,String> request) throws Exception {

        String question = request.get("question");
        String answer = request.get("answer");

        String prompt = """
You are a strict technical interview evaluator.

Evaluate the candidate answer strictly based on the question and answer provided.

INTERVIEW QUESTION:
%s

CANDIDATE ANSWER:
%s

Rules:
1. Score must be between 1 and 10 only.
2. Be strict and realistic.
3. If the answer is too short, vague, generic, irrelevant, incomplete, or incorrect, give a low score.
4. Do not assume missing technical details.
5. Evaluate only what is explicitly written in the answer.
6. Do NOT add any introduction or extra explanation.
7. Return the response in EXACTLY this format and nothing else:

Score: (1-10)

Strengths:
- point 1
- point 2
- point 3

Improvements:
- point 1
- point 2
- point 3

Ideal Answer:
A concise improved interview-ready answer in 4 to 8 lines.

Do not use markdown code blocks.
Do not return JSON.
Do not add extra headings or text.
""".formatted(question, answer);

        return novaService.askNova(prompt);
    }

    @PostMapping("/interview-summary")
    public ResponseEntity<String> interviewSummary(@RequestBody InterviewSummaryRequest request) {

        String result = interviewService.generateInterviewSummary(
                request.getQuestions(),
                request.getAnswers()
        );

        return ResponseEntity.ok(result);
    }
}
