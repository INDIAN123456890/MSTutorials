package com.msproject.chatbot;

import java.util.List;
import com.msproject.TableData;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatbotService {

    private final IntentRecognizer recognizer;
    private final ChatbotDataInterface data;
    private Matcher matcher;
    private DashboardSummary summary;
    
    public ChatbotService(IntentRecognizer recognizer, ChatbotDataInterface data) {
        this.recognizer = recognizer;
        this.data = data;
    }

    public ChatbotResponse processMessage(String message) {

        ChatbotIntent intent = recognizer.recognize(message);

        switch (intent) {

            case TOP_STUDENTS:
            	List<TableData> topStudents = data.getTopStudents(5);

                if (topStudents.isEmpty()) {
                    return new ChatbotResponse("No student records found.", false);
                }

                StringBuilder topMessage = new StringBuilder("Top 5 Students:\n\n");

                int rank = 1;

                for (TableData student : topStudents) {

                    double average = (
                        student.getEngMarks() +
                        student.getMathMarks() +
                        student.getSciMarks() +
                        student.getSocMarks() +
                        student.getMarMarks() +
                        student.getHinMarks()
                    ) / 6.0;

                    topMessage.append(rank++)
                        .append(". ")
                        .append(student.getFirstName())
                        .append(" ")
                        .append(student.getLastName())
                        .append(" - ")
                        .append(String.format("%.2f", average))
                        .append("%\n");
                }

                return new ChatbotResponse(topMessage.toString(), true);
//                break;

            case TOPPER:
            	List<TableData> toppers = data.getTopperByStandard();

                if (toppers.isEmpty()) {
                    return new ChatbotResponse(
                        "No student records found.",
                        false
                    );
                }

                StringBuilder topperMessage =
                    new StringBuilder("Topper from Each Standard:\n\n");

                for (TableData student : toppers) {

                    double average = (
                        student.getEngMarks() +
                        student.getMathMarks() +
                        student.getSciMarks() +
                        student.getSocMarks() +
                        student.getMarMarks() +
                        student.getHinMarks()
                    ) / 6.0;

                    topperMessage.append("Standard: ")
                        .append(student.getStd())
                        .append("\nTopper: ")
                        .append(student.getFirstName())
                        .append(" ")
                        .append(student.getLastName())
                        .append("\nAverage: ")
                        .append(String.format("%.2f", average))
                        .append("%\n\n");
                }

                return new ChatbotResponse(
                    topperMessage.toString(),
                    true
                );
//                break;

            case STUDENT_LOOKUP:
            	
            	String studentName = extractStudentName(message);

                if (studentName == null || studentName.isBlank()) {
                    return new ChatbotResponse(
                        "Please provide the student's name.",
                        false
                    );
                }

                TableData student = data.getStudentDetails(studentName);

                if (student == null) {
                    return new ChatbotResponse(
                        "No student found with the name: " + studentName,
                        false
                    );
                }

                double studentAverage = (
                    student.getEngMarks() +
                    student.getMathMarks() +
                    student.getSciMarks() +
                    student.getSocMarks() +
                    student.getMarMarks() +
                    student.getHinMarks()
                ) / 6.0;

                String studentMessage =
                    "Student Details\n\n" +
                    "Name: " + student.getFirstName() + " " + student.getLastName() + "\n" +
                    "Standard: " + student.getStd() + "\n\n" +
                    "Subject Marks:\n" +
                    "English: " + student.getEngMarks() + "\n" +
                    "Math: " + student.getMathMarks() + "\n" +
                    "Science: " + student.getSciMarks() + "\n" +
                    "Social Studies: " + student.getSocMarks() + "\n" +
                    "Marathi: " + student.getMarMarks() + "\n" +
                    "Hindi: " + student.getHinMarks() + "\n\n" +
                    "Overall Average: " + String.format("%.2f", studentAverage) + "%";

                return new ChatbotResponse(studentMessage, true);
//                break;

            case FAILED_STUDENTS:
            	List<TableData> failedStudents = data.getFailedStudents();

                if (failedStudents.isEmpty()) {
                    return new ChatbotResponse("No failed students found.", true);
                }

                StringBuilder failedMessage = new StringBuilder("Failed Students:\n\n");

                for (TableData student1 : failedStudents) {

                    failedMessage.append("- ")
                        .append(student1.getFirstName())
                        .append(" ")
                        .append(student1.getLastName())
                        .append(" (")
                        .append(student1.getStd())
                        .append(")\n");
                }

                return new ChatbotResponse(failedMessage.toString(), true);
//                break;

            case SUBJECT_AVERAGE:
            	String subject = extractSubject(message);

                if (subject == null) {
                    return new ChatbotResponse(
                        "Please specify a valid subject: English, Math, Science, Social Studies, Marathi or Hindi.",
                        false
                    );
                }

                double average = data.getSubjectAverage(subject);

                return new ChatbotResponse(
                    "Average marks in " + subject.replace("_", " ") +
                    " are " + String.format("%.2f", average) + ".",
                    true
                );
//                break;

            case STUDENT_COUNT:
            	int count = data.getStudentCount();

                return new ChatbotResponse(
                    "There are " + count + " students in the database.",
                    true
                );
//                break;

            case FILTER_BY_STANDARD:
            	
            	String standard = extractStandard(message);

                if (standard == null) {
                    return new ChatbotResponse(
                        "Please specify the standard. For example: Show students from standard 10th.",
                        false
                    );
                }

                List<TableData> standardStudents = data.getStudentsByStandard(standard);

                if (standardStudents.isEmpty()) {
                    return new ChatbotResponse("No students found in standard " + standard + ".",
                        false
                    );
                }

                StringBuilder standardMessage =
                    new StringBuilder("Students from Standard " + standard + ":\n\n");

                for (TableData student1 : standardStudents) {

                    standardMessage.append(student1.getFirstName())
                        .append(" ")
                        .append(student1.getLastName())
                        .append("\n");
                }

                return new ChatbotResponse(
                    standardMessage.toString(),
                    true
                );
//                break;

            case DASHBOARD_SUMMARY:
            	
            	summary = data.getDashboardSummary();

                if (summary.getTotalStudents() == 0) {
                    return new ChatbotResponse(
                        "There are currently no student records in the database.",
                        false
                    );
                }

                String dashboardMessage =
                    "Overall Dashboard Summary\n\n" +
                    "Total Students: " + summary.getTotalStudents() + "\n" +
                    "Overall Average: " +
                        String.format("%.2f", summary.getOverallAverage()) + "%\n" +
                    "Passed Students: " + summary.getPassedStudents() + "\n" +
                    "Failed Students: " + summary.getFailedStudents() + "\n" +
                    "Highest Student Average: " +
                        String.format("%.2f", summary.getHighestMarks()) + "%\n" +
                    "Lowest Student Average: " +
                        String.format("%.2f", summary.getLowestMarks()) + "%";

                return new ChatbotResponse(dashboardMessage, true);
//                break;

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
    
    private String extractSubject(String message) {

        message = message.toLowerCase();

        if (message.contains("english")) return "english";
        if (message.contains("math")) return "math";
        if (message.contains("science")) return "science";

        if (message.contains("social studies") ||
            message.contains("soc studies")) {
            return "soc_studies";
        }

        if (message.contains("marathi")) return "marathi";
        if (message.contains("hindi")) return "hindi";

        return null;
    }
    
    private String extractStandard(String message) {

        matcher = Pattern.compile("\\b(?:standard|class)\\s+(\\d{1,2}/[A-Za-z])\\b",
                     Pattern.CASE_INSENSITIVE).matcher(message);

        if (matcher.find()) {
            return matcher.group(1).toUpperCase();
        }

        return null;
    }
    
    private String extractStudentName(String message) {

        String[] prefixes = {
            "find student",
            "search student",
            "student details",
            "lookup student",
            "details of student",
            "marks of",
            "marks for"
        };

        String lowerMessage = message.toLowerCase().trim();

        for (String prefix : prefixes) {
            if (lowerMessage.startsWith(prefix)) {
                return message.substring(prefix.length()).trim();
            }
        }

        return null;
    }
    
}
