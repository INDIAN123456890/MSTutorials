package com.msproject;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.border.Border;

public class MenuBar extends JMenuBar implements DisplayControls{

	private JMenu dispBut;
	private JMenu dashBut;
	private RefreshDashboard rd;
	private static JCheckBoxMenuItem leftSideEnabler;
	private static JCheckBoxMenuItem tableEnabler; 
	private static JCheckBoxMenuItem graphEnabler;
	private LeftPanel lf;
	
	public MenuBar() {
		MenuBarSettings();
		addMenus();
	}
	
	private void MenuBarSettings() {
		
		setLayout(new FlowLayout(FlowLayout.LEFT));
		Dimension dim = new Dimension();
		dim.height = 50;
		setPreferredSize(dim);
		Border innerBorder = BorderFactory.createTitledBorder("Menu Bar");
		Border outerBorder = BorderFactory.createEmptyBorder(1,5,5,5);
		setBorder(BorderFactory.createCompoundBorder(innerBorder, outerBorder));
		
	}
	
	private void addMenus() {
		
		dispBut = new JMenu("Display");
		dashBut = new JMenu("Dashboard");
		
		JMenuItem refresh = new JMenuItem("Refresh the Dashboard!");
//		refresh.setMnemonic(KeyEvent.VK_R);
//		setMnemonic is for JMenu whereas setAccelerator is for JMenuItems
		refresh.setAccelerator(
			    KeyStroke.getKeyStroke(KeyEvent.VK_R, KeyEvent.CTRL_DOWN_MASK)
		);
		
//		exitBut.setMnemonic(
//				KeyEvent.VK_ESCAPE
//		);
		
		dashBut.add(refresh);
		
		refresh.addActionListener(e -> {
			if (rd!= null) {
				rd.refreshDashboard();
			}
		});
		
		leftSideEnabler = new JCheckBoxMenuItem("Disable Data Insertion");
		tableEnabler = new JCheckBoxMenuItem("Disable Tabular Data");
		graphEnabler = new JCheckBoxMenuItem("Disable Graphical Data");
		
		dispBut.add(leftSideEnabler);
		dispBut.add(tableEnabler);
		dispBut.add(graphEnabler);
		UIManager.put("CheckBoxMenuItem.doNotCloseOnMouseClick", true);
		
		add(dispBut);
		add(dashBut);
		
	}
	
	public void setRefreshDashboard(RefreshDashboard rd) {
		this.rd = rd;
	}
	
	@Override
	public void setDisplayControls(LeftPanel leftSide, JTabbedPane tabbedPane, RightPanel rightSide, DashboardPanel dashboard) {
	
	    // 1. Enable/Disable Data Insertion
	    leftSideEnabler.setSelected(false);
	
	    leftSideEnabler.addActionListener(e -> {
	        setLeftPanelVisibility(leftSide, !leftSideEnabler.isSelected());
	    });
	
	    // 2. Show/Hide Tabular Data
	    tableEnabler.setSelected(false);
	
	    tableEnabler.addActionListener(e -> {
	        setTabVisibility(tabbedPane, rightSide, "Tabular Data", 0, !tableEnabler.isSelected());
	    });
	
	    // 3. Show/Hide Graphical Data
	    graphEnabler.setSelected(false);
	
	    graphEnabler.addActionListener(e -> {
	        setTabVisibility(tabbedPane, dashboard, "Graphs", 1, !graphEnabler.isSelected());
	    });
	    
	}
	
	private void setTabVisibility(JTabbedPane tabbedPane, java.awt.Component component, String title, int originalIndex, boolean visible) {
	
	    int currentIndex = tabbedPane.indexOfComponent(component);
	
	    if (!visible && currentIndex != -1) {
	
	    	tabbedPane.removeTabAt(currentIndex);
	
	    } else if (visible && currentIndex == -1) {
	
	        tabbedPane.insertTab(title, null, component, null, Math.min(originalIndex, tabbedPane.getTabCount()));
	
	    }
	
	    tabbedPane.revalidate();
	    tabbedPane.repaint();
	}
	
	private void setLeftPanelVisibility(java.awt.Component component, boolean visible) {

		component.setVisible(visible);
		
		component.getParent().revalidate();
		component.getParent().repaint();
	
	}


}
