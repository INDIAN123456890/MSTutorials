package com.msproject;

import java.util.List;

import com.msproject.chatbot.DashboardSummary;

public interface DatabaseAnalyticsInterface {
	
	public double getAverage(String subject);
	public int getStudentCount();
	public int getPassCount();
	public int getFailCount();
	public String getTopperName();
	public double getTopperPercentage();
	public List<TableData> getTopStudents(int limit);
	public List<TableData> getFailedStudents();
	public List<TableData> getStudentsByStandard(String standard);
	public TableData getStudentDetails(String name);
	public List<TableData> getTopperByStandard();
	public DashboardSummary getDashboardSummary();
	
}
