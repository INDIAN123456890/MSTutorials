package com.msproject;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ManageTableSorter implements DocumentListener{
	
	private RowFilterInterface rfi;
	
	public ManageTableSorter(RowFilterInterface rfi) {
		this.rfi = rfi;
	}
	
	@Override
	public void insertUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		updateFilter(e);
	}

	@Override
	public void removeUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		updateFilter(e);
	}

	@Override
	public void changedUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		updateFilter(e);
	}
	
	private void updateFilter(DocumentEvent e) {
		
		String text = e.getDocument().getLength() == 0 ? "" : getDocumentText(e);
	    rfi.applyFilter(text);
	    
	}
	
	private String getDocumentText(DocumentEvent e) {
        
		try {
            return e.getDocument().getText(0, e.getDocument().getLength());
        } catch (javax.swing.text.BadLocationException ex) {
            ex.printStackTrace();
            return "";
        }
		
    }
	
}
