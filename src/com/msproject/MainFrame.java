package com.msproject;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;

import com.msproject.chatbot.ChatbotLauncher;
import com.msproject.customization.ThemeColors;
import com.msproject.customization.ThemeManager;
import com.msproject.report.ReportGenerator;
import com.msproject.report.ReportService;

public class MainFrame extends JFrame {
	
	private LeftPanel leftSide;
	private RightPanel rightSide;
	private MenuBar menu;
//	private DatabaseInterface di;
//	private RefreshDashboard rd;
	private DashboardPanel dp;
//	private TableExporterInterface tei;
	private ThemeManager tm;
	private TableImageExporter tie;
	private JTabbedPane tabbedPane;
	private JSplitPane split;
	private JScrollPane scroll;
	private ChatbotLauncher chatbotLauncher;
	private ReportService reportService;
	
	public MainFrame() {
		
		super("MSTutorials");
		tm = new ThemeManager(new ThemeColors());
		tm.setDarkMode(false);
		frameSettings();
		setIcon();
		addComponents();
		setVisible(true);
		
	}
	
	private void frameSettings() {
		
		Dimension dim = new Dimension();
		dim.width = 1400;
		dim.height = 720;
		setSize(dim);
//		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
	}
	
	private void setIcon() {
		
		ImageIcon img = new ImageIcon("src/images/java.png");
		setIconImage(img.getImage());
		
	}
	
	private void addComponents() {
		
		leftSide = new LeftPanel();
		rightSide = new RightPanel();
		dp = new DashboardPanel();
		menu = new MenuBar(tm);
		tie = new TableImageExporter();
		
		// Jasper Report service
		reportService = new ReportService(new ReportGenerator());
		
		menu.setRefreshDashboard(dp);
		menu.setTableExporter(tie);
		menu.setReportService(reportService);
		
		leftSide.setButtonListener(rightSide);
		
		scroll = new JScrollPane(leftSide);
		tabbedPane = new JTabbedPane();
		manageSplit(scroll, tabbedPane);
		
		tabbedPane.addTab("Tabular Data",rightSide);
		tabbedPane.addTab("Graphs",dp);
		
		menu.setDisplayControls(split, scroll, leftSide, tabbedPane, rightSide, dp);
		
//		add(scroll, BorderLayout.WEST);
//		add(split, BorderLayout.CENTER);
//		add(menu, BorderLayout.NORTH);
		
		JPanel appContent = new JPanel(new BorderLayout());
		appContent.add(split, BorderLayout.CENTER);
		appContent.add(menu, BorderLayout.NORTH);
		
		chatbotLauncher = new ChatbotLauncher(appContent);
		setContentPane(chatbotLauncher);
		
	}
	
	private void manageSplit(JScrollPane scroll, JTabbedPane tabbedPane) {
		
		split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, tabbedPane);
		
		split.setDividerLocation(280);
		split.setDividerSize(8);
		split.setResizeWeight(0.25);
		split.setContinuousLayout(true);
		split.setOneTouchExpandable(true);
		
//		split.setEnabled(true);
	}
}