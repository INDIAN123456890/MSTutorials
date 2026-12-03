package com.msproject;

public interface DatabaseAnalyticsInterface {
	
	public double getAverage(String subject);
	public int getStudentCount();
	public int getPassCount();
	public int getFailCount();
	public String getTopperName();
	public double getTopperPercentage();
	
}
