package com.msproject.report;

import java.io.InputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.Date;
import java.text.SimpleDateFormat;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class ReportGenerator implements ReportGeneratorInterface {

    @Override
    public void generateReport(ReportData student) {

        if (student == null) {
            JOptionPane.showMessageDialog(null, "Please select a student first.",
                "Report Generation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Student Report Card");
        fileChooser.setSelectedFile(
            new File("Student_Report_" + student.getId() + ".pdf")
        );

        int choice = fileChooser.showSaveDialog(null);

        if (choice != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File outputFile = fileChooser.getSelectedFile();

        if (!outputFile.getName().toLowerCase().endsWith(".pdf")) {
            outputFile = new File(outputFile.getAbsolutePath() + ".pdf");
        }

        try {
            InputStream reportStream = getClass().getResourceAsStream("/reports/StudentReport.jrxml");

            if (reportStream == null) {
                throw new IllegalStateException(
                    "StudentReport.jrxml not found in /reports/"
                );
            }

            JasperReport jasperReport;

            try (reportStream) {
                jasperReport = JasperCompileManager.compileReport(reportStream);
            }

            Map<String, Object> parameters = new HashMap<>();

            parameters.put("SCHOOL_NAME", "MS Tutorials");
            parameters.put("SCHOOL_ADDRESS", "Academic Performance Report");
            parameters.put("ACADEMIC_YEAR", "2026 - 2027");
            parameters.put("REPORT_DATE", new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(Collections.singletonList(student));

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            JasperExportManager.exportReportToPdfFile(jasperPrint, outputFile.getAbsolutePath());

            JOptionPane.showMessageDialog(null, "Student report generated successfully!\n" + outputFile.getAbsolutePath(),
                "Report Generated", JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(null, "Unable to generate student report.\n" + e.getMessage(),
                "Report Generation Error", JOptionPane.ERROR_MESSAGE
            );
        }
        
    }
    
}
