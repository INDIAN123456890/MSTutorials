package com.msproject.chatbot;

public class DashboardSummary {

    private int totalStudents;
    private double overallAverage;
    private int passedStudents;
    private int failedStudents;
    private double highestMarks;
    private double lowestMarks;

    public DashboardSummary(int totalStudents, double overallAverage, int passedStudents,
                            int failedStudents, double highestMarks, double lowestMarks) {

        this.totalStudents = totalStudents;
        this.overallAverage = overallAverage;
        this.passedStudents = passedStudents;
        this.failedStudents = failedStudents;
        this.highestMarks = highestMarks;
        this.lowestMarks = lowestMarks;
        
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public double getOverallAverage() {
        return overallAverage;
    }

    public int getPassedStudents() {
        return passedStudents;
    }

    public int getFailedStudents() {
        return failedStudents;
    }

    public double getHighestMarks() {
        return highestMarks;
    }

    public double getLowestMarks() {
        return lowestMarks;
    }

}