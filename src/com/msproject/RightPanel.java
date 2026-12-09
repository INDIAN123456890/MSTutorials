package com.msproject;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class RightPanel extends JPanel implements buttonClickListener,RowFilterInterface {
	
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
	private JButton deleteDatabase;
	private List<Integer> pendingDeleteIds = new ArrayList<>();
	private JPanel mainSouth;
	private JPanel search;
	private JTextField searchBar;
	private ManageTableSorter mts;
	private TableRowSorter<DefaultTableModel> sorter; 
	
	public RightPanel() {
		
		RightPanelSettings();
		addComponents();
		this.di = new Database();
		setSubmitButton(di);
		setDisplayButton(di);
		setClearButton();
		setDeleteDatabaseButton();
		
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
		
		addDeleteFeature();
		
		mainSouth = new JPanel(new BorderLayout());
		search = new JPanel(new FlowLayout(FlowLayout.LEFT));
		searchBar = new JTextField(10);
        search.add(new JLabel("Search for a record:"));
		search.add(searchBar);
		manageRowSorter(model);
		add(new JScrollPane(dataTable), BorderLayout.CENTER);
		
		bottomBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
//		add(bottomBar, BorderLayout.SOUTH);
		submitDatabase = new JButton("Save to Database!");
		displayDatabase = new JButton("Display the Database!");
		clearTable = new JButton("Clear the table");
		deleteDatabase = new JButton("Apply Database Deletions");
		
		bottomBar.add(deleteDatabase);
		deleteDatabase.setEnabled(false);
		
		bottomBar.add(submitDatabase);
		bottomBar.add(displayDatabase);
		bottomBar.add(clearTable);
		
		mainSouth.add(search, BorderLayout.WEST);
		mainSouth.add(bottomBar, BorderLayout.CENTER);
		mainSouth.setPreferredSize(new Dimension(50, 60));
		setMainSouthBorder(mainSouth);
		
		add(mainSouth, BorderLayout.SOUTH);
		
	}
	
	private void manageRowSorter(DefaultTableModel model) {
		
		sorter = new TableRowSorter<>(model);
		dataTable.setRowSorter(sorter);
		
		searchBar.getDocument().addDocumentListener(new ManageTableSorter(this));
		
	}
	private void setMainSouthBorder(JPanel mainSouth) {
		
		Border outerBorder = BorderFactory.createRaisedSoftBevelBorder();
		Border setBorder = BorderFactory.createEmptyBorder(8,2,2,2);
		mainSouth.setBorder(BorderFactory.createCompoundBorder(outerBorder, setBorder));
		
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
	
	public JTable getDataTable() {
		return this.dataTable;
	}
	
	// Jasper Report data sending
	public TableData getSelectedStudent() {
	
	    int selectedRow = dataTable.getSelectedRow();
	
	    if (selectedRow == -1) {
	        return null;
	    }
	
	    // Convert view index to model index because sorting/filtering is enabled.
	    int modelRow = dataTable.convertRowIndexToModel(selectedRow);
	
	    return new TableData(
	        Integer.parseInt(model.getValueAt(modelRow, 0).toString()),
	        model.getValueAt(modelRow, 1).toString(),
	        model.getValueAt(modelRow, 2).toString(),
	        model.getValueAt(modelRow, 3).toString(),
	        Integer.parseInt(model.getValueAt(modelRow, 4).toString()),
	        Integer.parseInt(model.getValueAt(modelRow, 5).toString()),
	        Integer.parseInt(model.getValueAt(modelRow, 6).toString()),
	        Integer.parseInt(model.getValueAt(modelRow, 7).toString()),
	        Integer.parseInt(model.getValueAt(modelRow, 8).toString()),
	        Integer.parseInt(model.getValueAt(modelRow, 9).toString())
	    );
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
	        JOptionPane.showMessageDialog(this, "No new records to save!");
	        return;
	    }

	    try {

	        boolean saved = di.insert(newStudents);
	        if (saved) {
	        	
	            newStudents.clear();
	            JOptionPane.showMessageDialog(this, "Records saved successfully!");
	            
//	            Reload actual database records and IDs
	            di.display(model);

	        } else {
	            JOptionPane.showMessageDialog(this, "Unable to save records!");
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
	

	private void addDeleteFeature() {
	
	    JPopupMenu popup = new JPopupMenu();
	    JMenuItem deleteItem = new JMenuItem("Delete Record");
	    popup.add(deleteItem);
	
	    dataTable.addMouseListener(new MouseAdapter() {
	
	        @Override
	        public void mousePressed(MouseEvent e) {
	            showPopup(e);
	        }
	
	        @Override
	        public void mouseReleased(MouseEvent e) {
	            showPopup(e);
	        }
	
	        private void showPopup(MouseEvent e) {
	
	            if (e.isPopupTrigger()) {
	
	                int row = dataTable.rowAtPoint(e.getPoint());
	
	                if (row >= 0) {
	
	                    dataTable.setRowSelectionInterval(row, row);
	                    popup.show(dataTable, e.getX(), e.getY());
	
	                }
	            }
	        }
	    });
	
	    deleteItem.addActionListener(e -> {
	
	        int selectedRow = dataTable.getSelectedRow();
	
	        if (selectedRow == -1) {
	            return;
	        }
	
	        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
	
	        if (choice == JOptionPane.YES_OPTION) {
	
	            int modelRow = dataTable.convertRowIndexToModel(selectedRow);
	
	            int recordId = Integer.parseInt(
	                model.getValueAt(modelRow, 0).toString()
	            );

	            boolean isNewRecord = newStudents.removeIf(
	                student -> student.getId() == recordId
	            );
	
	            // Only database records that need pending DB deletion.
	            if (!isNewRecord && !pendingDeleteIds.contains(recordId)) {
	                pendingDeleteIds.add(recordId);
	            }
	
	            model.removeRow(modelRow);
	
	            deleteDatabase.setEnabled(!pendingDeleteIds.isEmpty());
	
	            JOptionPane.showMessageDialog(this, "Successfully deleted the record from the table!\n"
	                + (isNewRecord ? "This record was not saved in the database." : "Click 'Apply Database Deletions' to permanently delete it from the database."));
	        }
	    });
	}
	

	private void setDeleteDatabaseButton() {
	
	    deleteDatabase.addActionListener(e -> {
	
	        if (pendingDeleteIds.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "No pending database deletions!");
	            return;
	        }
	
	        int choice = JOptionPane.showConfirmDialog(this, "Permanently delete " + pendingDeleteIds.size()
	        					+ " record(s) from the database?", "Confirm Database Deletion",
	        						JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
	
	        if (choice == JOptionPane.YES_OPTION) {
	
	            boolean deleted = di.delete(new ArrayList<>(pendingDeleteIds));
	
	            if (deleted) {
	
	                pendingDeleteIds.clear();
	                deleteDatabase.setEnabled(false);
	
	                JOptionPane.showMessageDialog(this, "Successfully deleted the records from the database!");
	
	            } else {
	                JOptionPane.showMessageDialog(this, "Database deletion failed!", "ERROR", JOptionPane.ERROR_MESSAGE);
	            }
	            
	        }
	    });
	}

	@Override
	public void applyFilter(String text) {
		// TODO Auto-generated method stub
		
		if (text.trim().isEmpty()) {
	        sorter.setRowFilter(null);
	    } else {
	        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text)));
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