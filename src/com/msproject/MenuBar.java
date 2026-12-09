package com.msproject;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.border.Border;

//import com.msproject.customization.ThemeColors; Not used currently, if wanted can be used
import com.msproject.customization.ThemeManager;
import com.msproject.report.ReportService;

public class MenuBar extends JMenuBar implements DisplayControls{

	private JMenu dispBut;
	private JMenu dashBut;
	private JMenu settings;
	private RefreshDashboard rd;
	private TableExporterInterface tei;
	private static JCheckBoxMenuItem leftSideEnabler;
	private static JCheckBoxMenuItem tableEnabler; 
	private static JCheckBoxMenuItem graphEnabler;
	private static JCheckBoxMenuItem darkMode;
	private static JMenuItem refresh;
	private static JMenuItem export;
	private RightPanel rp;
	private int previousDividerLocation = 280;
	private int result;
	private ThemeManager tm;
	private ReportService reportService;
	private JMenuItem generateReport;
	
	public MenuBar(ThemeManager tm) {
		this.tm = tm;
		MenuBarSettings();
		addMenus();
	}
	
	private void MenuBarSettings() {
		
		setLayout(new FlowLayout(FlowLayout.LEFT));
		Dimension dim = new Dimension();
		dim.height = 45;
		setPreferredSize(dim);
		Border outerBorder = BorderFactory.createTitledBorder("Menu Bar");
		Border innerBorder = BorderFactory.createEmptyBorder(0,3,5,3);
		setBorder(BorderFactory.createCompoundBorder(outerBorder, innerBorder));
		
	}
	
	private void addMenus() {
		
		dispBut = new JMenu("Display");
		dashBut = new JMenu("Dashboard/Export");
		settings = new JMenu("UI Settings");
		
		//Dashboard/Export implementations
		refresh = new JMenuItem("Refresh the Dashboard!");
		export = new JMenuItem("Export the Student Record!");
		generateReport = new JMenuItem("Generate Student Report Card");
//		refresh.setMnemonic(KeyEvent.VK_R);
//		setMnemonic is for JMenu whereas setAccelerator is for JMenuItems
		refresh.setAccelerator(
			    KeyStroke.getKeyStroke(KeyEvent.VK_R, KeyEvent.CTRL_DOWN_MASK)
		);
		
//		rp = new RightPanel(); Wrong implementation: causing duplicate object creation
		export.setAccelerator(
			    KeyStroke.getKeyStroke(KeyEvent.VK_E, KeyEvent.CTRL_DOWN_MASK)
		);
		
		generateReport.setAccelerator(
				KeyStroke.getKeyStroke(KeyEvent.VK_G, KeyEvent.CTRL_DOWN_MASK)
		);
		
		dashBut.add(refresh);
		dashBut.add(export);
		dashBut.add(generateReport);
		
		setDashButActionListener();
		
		// Display Implementations
		leftSideEnabler = new JCheckBoxMenuItem("Disable Data Insertion");
		tableEnabler = new JCheckBoxMenuItem("Disable Tabular Data");
		graphEnabler = new JCheckBoxMenuItem("Disable Graphical Data");
		
		dispBut.add(leftSideEnabler);
		dispBut.add(tableEnabler);
		dispBut.add(graphEnabler);
		UIManager.put("CheckBoxMenuItem.doNotCloseOnMouseClick", true);
		
		// UI Settings Implementations
		darkMode = new JCheckBoxMenuItem("Enable Dark Mode");
		darkMode.addActionListener(e -> {
			tm.setDarkMode(darkMode.isSelected());
		});
		settings.add(darkMode);
		
		// Adding all the Menu's
		add(dispBut);
		add(dashBut);
		add(settings);
		
	}
	
	public void setRefreshDashboard(RefreshDashboard rd) {
		this.rd = rd;
	}
	
	public void setTableExporter(TableExporterInterface tei) {
		this.tei = tei;
	}
	
	public void setReportService(ReportService reportService) {
	    this.reportService = reportService;
	}
	
	@Override
	public void setDisplayControls(JSplitPane split, JScrollPane scroll, LeftPanel leftSide, JTabbedPane tabbedPane, RightPanel rightSide, DashboardPanel dashboard) {
		
		this.rp = rightSide;
	    leftSideEnabler.setSelected(false);
	
	    leftSideEnabler.addActionListener(e -> {
	        setLeftPanelVisibility(split, scroll, !leftSideEnabler.isSelected());
	    });
	
	    tableEnabler.setSelected(false);
	
	    tableEnabler.addActionListener(e -> {
	        setTabVisibility(split, tabbedPane, rightSide, "Tabular Data", 0, !tableEnabler.isSelected());
	    });
	
	    graphEnabler.setSelected(false);
	
	    graphEnabler.addActionListener(e -> {
	        setTabVisibility(split, tabbedPane, dashboard, "Graphs", 1, !graphEnabler.isSelected());
	    });
	    
	}
	
	private void setTabVisibility(JSplitPane split, JTabbedPane tabbedPane, java.awt.Component component, String title, int originalIndex, boolean visible) {
	
	    int currentIndex = tabbedPane.indexOfComponent(component);
	
	    if (!visible && currentIndex != -1) {
	
	    	tabbedPane.removeTabAt(currentIndex);
	
	    } else if (visible && currentIndex == -1) {
	
	        tabbedPane.insertTab(title, null, component, null, Math.min(originalIndex, tabbedPane.getTabCount()));
	
	    }
	    
	    updateRightSide(split, tabbedPane);
	    tabbedPane.revalidate();
	    tabbedPane.repaint();
	}
	
	private void setLeftPanelVisibility(JSplitPane split, JScrollPane scroll, boolean visible) {

		if (!visible) {
			previousDividerLocation = split.getDividerLocation();
			split.setLeftComponent(null);
		}
		else {
			split.setLeftComponent(scroll);
			split.setDividerLocation(previousDividerLocation);
		}
		
		split.revalidate();
		split.repaint();
	
	}

	private void updateRightSide(JSplitPane split, JTabbedPane tabbed) {
		
		if(tabbed.getTabCount() == 0) {
			split.setRightComponent(null);
		}
		else {
			split.setRightComponent(tabbed);
		}
		
		split.revalidate();
		split.repaint();
		
	}
	
	private void setDashButActionListener() {
		
		refresh.addActionListener(e -> {
			if (rd!= null) {
				rd.refreshDashboard();
			}
		});
		
		export.addActionListener(e -> {
			if (tei != null && rp!= null) {
//				JTable table = rp.getDataTable();
//				System.out.println("Table: " + table);
//				System.out.println("Width: " + table.getWidth());
//				System.out.println("Height: " + table.getHeight());
//				System.out.println("Rows: " + table.getRowCount());
				JFileChooser chooser = new JFileChooser();
				chooser.setSelectedFile(new File("Student_Report.png"));
				result = chooser.showSaveDialog(this);
				
				if (result == JFileChooser.APPROVE_OPTION) {
					File file = chooser.getSelectedFile();
					tei.exportTable(rp.getDataTable(), file, "png");
				}
				
			}
			else {
				JOptionPane.showMessageDialog(null, "Student Report Not Created", "Report Creation Message", JOptionPane.ERROR_MESSAGE, null);
			}
		});
		
		generateReport.addActionListener(e -> {

		    if (reportService == null || rp == null) {
		        JOptionPane.showMessageDialog(this, "Report service is not initialized!",
		            "Report Generation", JOptionPane.ERROR_MESSAGE);
		        return;
		    }

		    TableData selectedStudent = rp.getSelectedStudent();

		    if (selectedStudent == null) {
		        JOptionPane.showMessageDialog(this, "Please select a student from the table first.",
		            "No Student Selected", JOptionPane.WARNING_MESSAGE);
		        return;
		    }

		    reportService.generateStudentReport(selectedStudent);

		});
	}
	
}