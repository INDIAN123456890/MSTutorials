package com.msproject;

import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;

public interface DisplayControls {
	
	public void setDisplayControls(JSplitPane split, JScrollPane scroll, LeftPanel leftSide, JTabbedPane tabbedPane, RightPanel rightSide, DashboardPanel dashboard);

}