
package com.msproject.chatbot;

public class ChatbotService {

    private final IntentRecognizer recognizer;

    public ChatbotService(IntentRecognizer recognizer) {
        this.recognizer = recognizer;
    }

    public ChatbotResponse processMessage(String message) {

        ChatbotIntent intent = recognizer.recognize(message);

        switch (intent) {

            case TOP_STUDENTS:
            	return new ChatbotResponse("Top students feature is coming soon.", true);
//                break;

            case TOPPER:
                break;

            case STUDENT_LOOKUP:
                break;

            case FAILED_STUDENTS:
                break;

            case SUBJECT_AVERAGE:
                break;

            case STUDENT_COUNT:
                break;

            case FILTER_BY_STANDARD:
                break;

            case DASHBOARD_SUMMARY:
                break;

            case GENERAL_QUERY:
                break;

            case UNKNOWN:
                break;

            default:
                break;
        }

        return new ChatbotResponse(
            "This feature is not implemented yet.",
            false
        );
    }
}
