
package com.msproject.report;

public class ReportData {

    private int id;
    private String firstName;
    private String lastName;
    private String standard;
    private int english;
    private int mathematics;
    private int science;
    private int socialStudies;
    private int marathi;
    private int hindi;

    public ReportData(int id, String firstName, String lastName, String standard,
                      int english, int mathematics, int science,
                      int socialStudies, int marathi, int hindi) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.standard = standard;
        this.english = english;
        this.mathematics = mathematics;
        this.science = science;
        this.socialStudies = socialStudies;
        this.marathi = marathi;
        this.hindi = hindi;
        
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
	    return standard;
	}
	
	public int getEngMarks() {
	    return english;
	}
	
	public int getMathMarks() {
	    return mathematics;
	}
	
	public int getSciMarks() {
	    return science;
	}
	
	public int getSocMarks() {
	    return socialStudies;
	}
	
	public int getMarMarks() {
	    return marathi;
	}
	
	public int getHinMarks() {
	    return hindi;
	}

    public int getTotalMarks() {
        return english + mathematics + science + socialStudies + marathi + hindi;
    }

    public double getPercentage() {
        return getTotalMarks() / 6.0;
    }

    public boolean isPassed() {
        return english >= 35 && mathematics >= 35 && science >= 35 && socialStudies >= 35
                && marathi >= 35 && hindi >= 35;
    }
}
