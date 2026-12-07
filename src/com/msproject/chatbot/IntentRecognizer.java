
package com.msproject.chatbot;

public class IntentRecognizer {

    public ChatbotIntent recognize(String message) {

        if (message == null || message.isBlank()) {
            return ChatbotIntent.UNKNOWN;
        }

        message = message.toLowerCase().trim();

        // 1. TOP_STUDENTS
        if (message.matches(".*\\b(top|best)\\s+\\d+\\b.*") ||
            message.contains("top students") ||
            message.contains("best students") ||
            message.contains("top performers")) {

            return ChatbotIntent.TOP_STUDENTS;
        }

        // 2. TOPPER
        if (message.contains("topper") ||
            message.contains("highest scorer") ||
            message.contains("highest marks") ||
            message.contains("scored the highest") ||
            message.contains("who scored the most")) {

            return ChatbotIntent.TOPPER;
        }

        // 3. STUDENT_LOOKUP
        if (message.contains("find student") ||
            message.contains("search student") ||
            message.contains("student details") ||
            message.contains("lookup student") ||
            message.contains("details of student") ||
            message.contains("marks of") ||
            message.contains("marks for")) {

            return ChatbotIntent.STUDENT_LOOKUP;
        }

        // 4. FAILED_STUDENTS
        if (message.contains("failed students") ||
            message.contains("students who failed") ||
            message.contains("fail students") ||
            message.contains("failed student") ||
            message.contains("unsuccessful students")) {

            return ChatbotIntent.FAILED_STUDENTS;
        }

        // 5. SUBJECT_AVERAGE
        if (message.contains("average") ||
            message.contains("mean marks") ||
            message.contains("average marks") ||
            message.contains("subject average")) {

            return ChatbotIntent.SUBJECT_AVERAGE;
        }

        // 6. STUDENT_COUNT
        if (message.contains("how many") ||
            message.contains("student count") ||
            message.contains("total students") ||
            message.contains("number of students") ||
            message.contains("count students")) {

            return ChatbotIntent.STUDENT_COUNT;
        }

        // 7. FILTER_BY_STANDARD
        if (message.contains("standard") ||
            message.contains("class") ||
            message.contains("students from") ||
            message.contains("students in")) {

            return ChatbotIntent.FILTER_BY_STANDARD;
        }

        // 8. DASHBOARD_SUMMARY
        if (message.contains("dashboard") ||
            message.contains("overall performance") ||
            message.contains("performance summary") ||
            message.contains("overall statistics")) {

            return ChatbotIntent.DASHBOARD_SUMMARY;
        }

        // 9. GENERAL_QUERY
        if (message.contains("what can you do") ||
            message.contains("help me") ||
            message.contains("your features") ||
            message.contains("how can you help") ||
            message.equals("help") ||
            message.equals("hello") ||
            message.equals("hi") ||
            message.equals("hey")) {

            return ChatbotIntent.GENERAL_QUERY;
        }

        // 10. UNKNOWN
        return ChatbotIntent.UNKNOWN;
    }
    
//    Testing the logic
//    
//    public static void main(String[] args) {
//    	IntentRecognizer recognizer = new IntentRecognizer();
//
//        String[] testMessages = {
//            "Show top 5 students",
//            "Who is the topper?",
//            "Find student Sahil",
//            "Show failed students",
//            "Average marks in Maths",
//            "How many students are there?",
//            "Show students from 10th",
//            "Give dashboard summary",
//            "What can you do?",
//            "Tell me a joke"
//        };
//
//        for (String message : testMessages) {
//
//            ChatbotIntent intent = recognizer.recognize(message);
//
//            System.out.println("Message: " + message);
//            System.out.println("Intent: " + intent);
//            System.out.println("--------------------------------");
//        }
//    }
}
