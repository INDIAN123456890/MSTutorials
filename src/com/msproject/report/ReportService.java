package com.msproject.report;

import com.msproject.TableData;

public class ReportService {

    private ReportGeneratorInterface reportGenerator;

    public ReportService(ReportGeneratorInterface reportGenerator) {
        this.reportGenerator = reportGenerator;
    }

    public void generateStudentReport(TableData student) {

        if (student == null) {
            reportGenerator.generateReport(null);
            return;
        }

        ReportData reportData = new ReportData(
            student.getId(),
            student.getFirstName(),
            student.getLastName(),
            student.getStd(),
            student.getEngMarks(),
            student.getMathMarks(),
            student.getSciMarks(),
            student.getSocMarks(),
            student.getMarMarks(),
            student.getHinMarks()
        );

        reportGenerator.generateReport(reportData);
    }
}
