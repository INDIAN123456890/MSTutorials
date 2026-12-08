package com.msproject.chatbot;

import java.util.List;

import com.msproject.TableData;

public interface ChatbotDataInterface {
	
	public int getStudentCount();
	public List<TableData> getTopStudents(int limit);
	public List<TableData> getTopperByStandard();
	public List<TableData> getFailedStudents();
	public double getSubjectAverage(String subject);
	public List<TableData> getStudentsByStandard(String standard);
	public TableData getStudentDetails(String name);
	public DashboardSummary getDashboardSummary();
	
}
