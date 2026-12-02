package com.msproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

public class RightPanel extends JPanel implements buttonClickListener {
	
//	private static final long serialVersionUID = 1L;
	private JTable dataTable;
	private DefaultTableModel model;
	private static int id = 0;
	private JButton submitDatabase; 
	private JButton displayDatabase;
	private JButton clearTable;
	private DatabaseInterface di;
	private List<TableData> td;
	private JPanel bottomBar;
	private List<TableData> newStudents = new ArrayList<>();
//
	public RightPanel() {
		
		RightPanelSettings();
		addComponents();
		this.di = new Database();
		setSubmitButton(di);
		setDisplayButton(di);
		setClearButton();
	}
	
	private void RightPanelSettings() {
		
		setLayout(new BorderLayout());
		
		Border innerBorder = BorderFactory.createTitledBorder("Data will be shown here!");
		Border outerBorder = BorderFactory.createEmptyBorder(5,5,5,5);
		
		setBorder(BorderFactory.createCompoundBorder(innerBorder, outerBorder));
		
	}
	
	private void addComponents() {
		
		String[] columns = {"id", "First Name", "Last Name", "Standard", "English", "Maths", "Science", "Social Studies", "Marathi", "Hindi"};
		
		model = new DefaultTableModel(columns, 0);
		dataTable = new JTable(model);
		add(new JScrollPane(dataTable), BorderLayout.CENTER);
		
		bottomBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
		add(bottomBar, BorderLayout.SOUTH);
		submitDatabase = new JButton("Save to Database!");
		displayDatabase = new JButton("Display the Database!");
		clearTable = new JButton("Clear the table");
		
		bottomBar.add(submitDatabase);
		bottomBar.add(displayDatabase);
		bottomBar.add(clearTable);
		
	}
	
	@Override
	public void buttonClicked(TableData td) {
			// TODO Auto-generated method stub
		model.addRow(new Object[] {
				id++,
				td.getFirstName(),
				td.getLastName(),
				td.getStd(),
				td.getEngMarks(),
				td.getMathMarks(),
				td.getSciMarks(),
				td.getSocMarks(),
				td.getMarMarks(),
				td.getHinMarks()
		});	
		newStudents.add(td);
		
	}
	
	public void setSubmitButton(DatabaseInterface di) {
		
		this.di = di;
		submitDatabase.addActionListener(e -> {
			submitDatabase(di);
		});
	
	}
	
	private void submitDatabase(DatabaseInterface di) {
		
//		try {
//			List<TableData> td = new ArrayList<>();
////			List<TableData> newStudents = new ArrayList<>();
//			
//		    for (int i = 0; i < model.getRowCount(); i++) {
//
//		        TableData data = new TableData(
//		            Integer.parseInt(model.getValueAt(i, 0).toString()),
//		            model.getValueAt(i, 1).toString(),
//		            model.getValueAt(i, 2).toString(),
//		            model.getValueAt(i, 3).toString(),
//		            Integer.parseInt(model.getValueAt(i, 4).toString()),
//		            Integer.parseInt(model.getValueAt(i, 5).toString()),
//		            Integer.parseInt(model.getValueAt(i, 6).toString()),
//		            Integer.parseInt(model.getValueAt(i, 7).toString()),
//		            Integer.parseInt(model.getValueAt(i, 8).toString()),
//		            Integer.parseInt(model.getValueAt(i, 9).toString())
//		        );
//		        td.add(data);
//		    }
//		    di.insert(td);
//			
//		} catch(Exception ex) {
//			ex.printStackTrace();
//		}
		
		if (newStudents.isEmpty()) {
	        JOptionPane.showMessageDialog(
	            this, "No new records to save!"
	        );
	        return;
	    }

	    try {

	        boolean saved = di.insert(newStudents);
	        if (saved) {
	            newStudents.clear();

	            JOptionPane.showMessageDialog(
	                this, "Records saved successfully!"
	            );

	        } else {

	            JOptionPane.showMessageDialog(
	                this, "Unable to save records!"
	            );
	        }

	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	
	}
	
	public void setDisplayButton(DatabaseInterface di) {
		
		this.di = di;
		displayDatabase.addActionListener(e -> {
			displayDatabase(di);
		});
		
	}
	
	private void displayDatabase(DatabaseInterface di) {
		
		try {
			
			di.display(model);		
			
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	private void setClearButton() {
		
		try {
			clearTable.addActionListener(e -> {
				int choice = JOptionPane.showConfirmDialog(JOptionPane.getFrameForComponent(dataTable), "Do you really wanna delete the table?", "CONFIRMATION", JOptionPane.YES_NO_OPTION);
				if (choice == JOptionPane.YES_OPTION) {
					if(model.getRowCount() == 0) {
						JOptionPane.showMessageDialog(JOptionPane.getFrameForComponent(dataTable),"Table is not filled.", "TABLE EMPTY ISSUE!", JOptionPane.WARNING_MESSAGE);
					}
					else {
						id = 0;
						model.setRowCount(0);	
						JOptionPane.showMessageDialog(JOptionPane.getFrameForComponent(dataTable),"Table has been successfully deleted!", "TABLE DELETED!", JOptionPane.INFORMATION_MESSAGE);
					}
				}
				else {
					JOptionPane.showMessageDialog(JOptionPane.getFrameForComponent(dataTable), "You cancelled the Clear Process!");
				}
			});
			
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(JOptionPane.getFrameForComponent(dataTable), ex, "Unable to clear the table!", JOptionPane.ERROR_MESSAGE);
		}
		
	}
	
//	public void setRightPanelVisible(boolean selection) {
//		setVisible(selection);
//		if(getParent() != null) {
//			getParent().revalidate();
//			getParent().repaint();
//		}
//	}
}