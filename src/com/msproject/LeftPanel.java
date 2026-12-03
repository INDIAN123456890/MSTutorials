package com.msproject;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class LeftPanel extends JPanel {
	
	private JLabel name;
	private JLabel surName;
	private JLabel std;
	private JLabel eng;
	private JLabel math;
	private JLabel sci;
	private JLabel socstd;
	private JLabel mar;
	private JLabel hin;
	
	private JTextField nameField;
	private JTextField surNameField;
	private JTextField stdField;
	private JTextField engField;
	private JTextField mathField;
	private JTextField sciField;
	private JTextField socstdField;
	private JTextField marField;
	private JTextField hinField;
	
	private JButton butt;
	private String buttFilePath;
	private buttonClickListener bcl;
	private int id = 0;
	
	public LeftPanel() {
		
		LeftPanelSettings();
		addComponentsLp();
		setLayoutManagement();
		setIcons();
		setButtonListener(bcl);
		
	}
	
	private void LeftPanelSettings() {
		
		setLayout(new GridBagLayout());
		Dimension dim = new Dimension();
		dim.width = 250;
		setPreferredSize(dim);
		
		Border innerBorder = BorderFactory.createTitledBorder("Insert Data");
		Border outerBorder = BorderFactory.createEmptyBorder(5,5,5,5);
		
		setBorder(BorderFactory.createCompoundBorder(innerBorder, outerBorder));
	}
	
	private void addComponentsLp() {
		
		name = new JLabel("First Name: ");
		surName = new JLabel("Last Name: ");
		nameField = new JTextField(10);
		surNameField = new JTextField(10);
		std = new JLabel("Standard: ");
		stdField = new JTextField(10);
		eng = new JLabel("English Marks: ");
		engField = new JTextField(10);
		math = new JLabel("Maths Marks: ");
		mathField = new JTextField(10);
		sci = new JLabel("Science Marks: ");
		sciField = new JTextField(10);
		socstd = new JLabel("Soc Std Marks: ");
		socstdField = new JTextField(10);
		mar = new JLabel("Marathi Marks: ");
		marField = new JTextField(10);
		hin = new JLabel("Hindi Marks: ");
		hinField = new JTextField(10);
		butt = new JButton();
		
	}
	
	private void setLayoutManagement() {
		
		GridBagConstraints gc = new GridBagConstraints();
		
		// First Row //
		
		gc.gridx = 0;
		gc.gridy = 0;
		gc.weightx = 0.2;
		gc.weighty = 0.2;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(0,0,0,5);
		add(name, gc);
		
		gc.gridx = 1;
		gc.gridy = 0;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(0,0,0,0);
		add(nameField, gc);
		
		// Second Row // 
		gc.gridx = 0;
		gc.gridy = 1;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(surName, gc);
		
		gc.gridx = 1;
		gc.gridy = 1;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(surNameField, gc);	
		
		// Third Row // 
		gc.gridx = 0;
		gc.gridy = 2;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(std, gc);
				
		gc.gridx = 1;
		gc.gridy = 2;
//		gc.weightx = 0.5;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(stdField, gc);
		
		// Fourth Row // 
		gc.gridx = 0;
		gc.gridy = 3;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(eng, gc);
				
		gc.gridx = 1;
		gc.gridy = 3;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(engField, gc);	
		
		// Fifth Row // 
		gc.gridx = 0;
		gc.gridy = 4;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(math, gc);
						
		gc.gridx = 1;
		gc.gridy = 4;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(mathField, gc);
				
		// Sixth Row // 
		gc.gridx = 0;
		gc.gridy = 5;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(sci, gc);
						
		gc.gridx = 1;
		gc.gridy = 5;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(sciField, gc);
		
		// Seventh Row // 
		gc.gridx = 0;
		gc.gridy = 6;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(socstd, gc);
						
		gc.gridx = 1;
		gc.gridy = 6;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(socstdField, gc);
		
		// Eight Row // 
		gc.gridx = 0;
		gc.gridy = 7;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(mar, gc);
						
		gc.gridx = 1;
		gc.gridy = 7;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(marField, gc);
		
		// Ninth Row // 
		gc.gridx = 0;
		gc.gridy = 8;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(20,0,0,5);
		add(hin, gc);
						
		gc.gridx = 1;
		gc.gridy = 8;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.LINE_START;
		gc.insets = new Insets(20,0,0,0);
		add(hinField, gc);
		
		// Tenth Row // 
		gc.gridx = 1;
		gc.gridy = 9;
//		gc.weightx = 0.1;
//		gc.weighty = 0.1;
		gc.anchor = GridBagConstraints.CENTER;
		gc.insets = new Insets(20,0,0,60);
		add(butt, gc);
		
	}
	
	private void setIcons() {
		
		buttFilePath = "C:/Users/sahil.s/MyProject_workspace/MSTutorials/src/images/submitButton.jpg";
		try {
			
			if(buttFilePath == null || buttFilePath.trim().isEmpty()) {
				throw new IllegalArgumentException("Path is incorrect: " + buttFilePath);
			}
			
			File file = new File(buttFilePath);
			if(!file.exists()) {
				throw new IllegalArgumentException("File isn't there at path: " + buttFilePath);
			}
			
			ImageIcon buttImage = new ImageIcon(buttFilePath);
			Image buttScaledImage = buttImage.getImage().getScaledInstance(40, 30, Image.SCALE_SMOOTH);
			butt.setIcon(new ImageIcon(buttScaledImage)); // .getImage().getScaledInstance(width,height,Image.SCALE_SMOOTH)
			
		} catch(Exception e) {
			System.out.println("Error Found!......");
			e.printStackTrace();
		}
		
	}
	
	public void setButtonListener(buttonClickListener bcl) {
		
		this.bcl = bcl;
		butt.addActionListener(e -> {
			buttonListener(bcl);
		});
	
	}
	
	public void buttonListener(buttonClickListener bcl) {
		
		try {
			id += 1;
			String firstName = nameField.getText().trim();
			String lastName = surNameField.getText().trim();
			String std = stdField.getText().trim();
			int engMarks = Integer.parseInt(engField.getText().trim());
			int mathMarks = Integer.parseInt(mathField.getText().trim());
			int sciMarks = Integer.parseInt(sciField.getText().trim());
			int socMarks = Integer.parseInt(socstdField.getText().trim());
			int marMarks = Integer.parseInt(marField.getText().trim());
			int hinMarks = Integer.parseInt(hinField.getText().trim());
			
			// Check empty fields
	        if (firstName.isEmpty() || lastName.isEmpty()
	                || std.isEmpty() || engField.getText().trim().isEmpty()
	                || mathField.getText().trim().isEmpty()
	                || sciField.getText().trim().isEmpty()
	                || socstdField.getText().trim().isEmpty()
	                || marField.getText().trim().isEmpty()
	                || hinField.getText().trim().isEmpty()) {

	            JOptionPane.showMessageDialog(
	                this, "Please fill all fields!"
	            );
	            
	            return;
	        }
			
			TableData data = new TableData(id, firstName, lastName, std, engMarks, mathMarks, sciMarks,
					socMarks, marMarks, hinMarks);
				
			if (bcl != null) {
	            bcl.buttonClicked(data);
	        }
			
			JOptionPane.showMessageDialog(this,
	                "Data submitted successfully!");
			
			nameField.setText("");
			surNameField.setText("");
			stdField.setText("");
			engField.setText("");
			mathField.setText("");
			sciField.setText("");
			socstdField.setText("");
			marField.setText("");
			hinField.setText("");
			
		} catch (Exception ex) {

	        ex.printStackTrace();
	        
	    }
	
	}
	
//	public void setLeftPanelVisible(boolean selection) {
//		setVisible(selection);
//		if(getParent() != null) {
//			getParent().revalidate();
//			getParent().repaint();
//		}
//	}
	
}
