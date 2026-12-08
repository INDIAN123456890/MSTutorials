package com.msproject.chatbot;

import java.util.List;

import com.msproject.DatabaseAnalyticsInterface;
import com.msproject.TableData;

public class ChatbotData implements ChatbotDataInterface{
	
	private final DatabaseAnalyticsInterface analytics;
	
	public ChatbotData(DatabaseAnalyticsInterface analytics) {
		this.analytics = analytics;
	}
	
	@Override
	public int getStudentCount() {
		// TODO Auto-generated method stub
		return analytics.getStudentCount();
	}

	@Override
	public List<TableData> getTopStudents(int limit) {
		// TODO Auto-generated method stub
		return analytics.getTopStudents(limit);
	}

	@Override
	public List<TableData> getTopperByStandard() {
		// TODO Auto-generated method stub
		return analytics.getTopperByStandard();
	}

	@Override
	public List<TableData> getFailedStudents() {
		// TODO Auto-generated method stub
		return analytics.getFailedStudents();
	}

	@Override
	public double getSubjectAverage(String subject) {
		// TODO Auto-generated method stub
		return analytics.getAverage(subject);
	}

	@Override
	public List<TableData> getStudentsByStandard(String standard) {
		// TODO Auto-generated method stub
		return analytics.getStudentsByStandard(standard);
	}

	@Override
	public TableData getStudentDetails(String name) {
		// TODO Auto-generated method stub
		return analytics.getStudentDetails(name);
	}

	@Override
	public DashboardSummary getDashboardSummary() {
		// TODO Auto-generated method stub
		return analytics.getDashboardSummary();
	}

}
