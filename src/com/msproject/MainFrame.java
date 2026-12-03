package com.msproject;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;

public class MainFrame extends JFrame {
	
	private LeftPanel leftSide;
	private RightPanel rightSide;
	private MenuBar menu;
//	private DatabaseInterface di;
	private DashboardPanel dp;
	private JTabbedPane tabbedPane;
	
	public MainFrame() {
		
		super("MSTutorials");
		frameSettings();
		setIcon();
		addComponents();
		
	}
	
	private void frameSettings() {
		
		Dimension dim = new Dimension();
		dim.width = 720;
		dim.height = 720;
		setSize(dim);
		setVisible(true);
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
		menu = new MenuBar();
		
		menu.setRefreshDashboard(dp);
		leftSide.setButtonListener(rightSide);
		
		tabbedPane = new JTabbedPane();
		tabbedPane.addTab("Tabular Data",rightSide);
		tabbedPane.addTab("Graphs",dp);
		
		menu.setDisplayControls(leftSide, tabbedPane, rightSide, dp);
		
		add(new JScrollPane(leftSide), BorderLayout.WEST);
		add(tabbedPane, BorderLayout.CENTER);
		add(menu, BorderLayout.NORTH);
		
	}
	
}