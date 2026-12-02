package com.msproject;

public class TableData {
	
	private int id;
	private String firstName;
	private String lastName;
	private String std;
	private int engMarks;
	private int mathMarks;
	private int sciMarks;
	private int socMarks;
	private int marMarks;
	private int hinMarks;
	
	public TableData(int id, String firstName, String lastName, String std, int engMarks, int mathMarks, int sciMarks, 
			int socMarks, int marMarks, int hinMarks) {
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.std = std;
		this.engMarks = engMarks;
		this.mathMarks = mathMarks;
		this.sciMarks = sciMarks;
		this.socMarks = socMarks;
		this.marMarks = marMarks;
		this.hinMarks = hinMarks;
		
	}
	
	public int getId() {
		return id;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getStd() {
		return std;
	}
	
	public int getEngMarks() {
		return engMarks;
	}
	
	public int getMathMarks() {
		return mathMarks;
	}
	
	public int getSciMarks() {
		return sciMarks;
	}
	
	public int getSocMarks() {
		return socMarks;
	}
	
	public int getMarMarks() {
		return marMarks;
	}
	
	public int getHinMarks() {
		return hinMarks;
	}
	
}
