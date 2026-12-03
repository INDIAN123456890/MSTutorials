package com.msproject;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

public class DashboardPanel extends JPanel implements RefreshDashboard{
	
	private JPanel summaryPanel;
	private JPanel chartsPanel;
	private static DatabaseAnalytics analytics;
	
	public DashboardPanel() {

	    setLayout(new BorderLayout());
	    
	    add(new JLabel("Loading Dashboard..."));
	    
	    loadDashboard();
	    
	}
	
	private void loadDashboard() {
		
		SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>(){

			@Override
			protected Void doInBackground() throws Exception {
				// TODO Auto-generated method stub
				analytics = new DatabaseAnalytics();
				createSummaryPanel();
			    createChartsPanel();
			    return null;
			}
			
			@Override
			protected void done() {
				
				removeAll();
				
				add(summaryPanel, BorderLayout.NORTH);
			    add(chartsPanel, BorderLayout.CENTER);
			    
			    revalidate();
	            repaint();
			}
			
		};
		worker.execute();
		
	}
	
	private void createSummaryPanel() {
		
//		DatabaseAnalytics analytics = new DatabaseAnalytics();
		
		int students = analytics.getStudentCount();
		double perc = analytics.getTopperPercentage();
		String topper = analytics.getTopperName();
		
		summaryPanel = new JPanel(
	            new GridLayout(1,3,10,10)
	        );

	    summaryPanel.add(
	            createCard("Students", String.valueOf(students))
	        );

	    summaryPanel.add(
	            createCard("Topper", topper)
	        );
	    
	    summaryPanel.add(
	            createCard("Tooper Score %", String.format("%.2f",perc))
	        );
	    
	    }

	private JPanel createCard(String title, String value) {

	        JPanel panel = new JPanel(
	            new BorderLayout()
	        );

	        panel.add(
	            new JLabel(
	                title,
	                SwingConstants.CENTER
	            ),
	            BorderLayout.NORTH
	        );

	        panel.add(
	            new JLabel(
	                value,
	                SwingConstants.CENTER
	            ),
	            BorderLayout.CENTER
	        );

	        return panel;
	    }
	
	private void createChartsPanel() {
		
	    chartsPanel =
	        new JPanel(
	            new GridLayout(2,1)
	        );
	
//	    DatabaseAnalytics analytics =
//	            new DatabaseAnalytics();
	
	    DefaultCategoryDataset ds =
	            new DefaultCategoryDataset();
	
	    ds.addValue(
	            analytics.getAverage("english"),
	            "Average",
	            "English"
	    );
	
	    ds.addValue(
	            analytics.getAverage("math"),
	            "Average",
	            "Maths"
	    );
	
	    ds.addValue(
	            analytics.getAverage("science"),
	            "Average",
	            "Science"
	    );
	
	    ds.addValue(
	            analytics.getAverage("soc_studies"),
	            "Average",
	            "Social"
	    );
	
	    ds.addValue(
	            analytics.getAverage("marathi"),
	            "Average",
	            "Marathi"
	    );
	
	    ds.addValue(
	            analytics.getAverage("hindi"),
	            "Average",
	            "Hindi"
	    );
	
	    JFreeChart barChart =
	            ChartFactory.createBarChart(
	                    "Subject Averages",
	                    "Subjects",
	                    "Marks",
	                    ds
	            );
	
	    chartsPanel.add(
	        new ChartPanel(barChart)
	    );
	
	    createPieChart();
	}
	
	private void createPieChart() {

//	    DatabaseAnalytics analytics =
//	            new DatabaseAnalytics();

	    DefaultPieDataset<String> pie =
	            new DefaultPieDataset<>();

	    pie.setValue(
	            "Pass",
	            analytics.getPassCount()
	    );

	    pie.setValue(
	            "Fail",
	            analytics.getFailCount()
	    );

	    JFreeChart pieChart =
	            ChartFactory.createPieChart(
	                    "Pass vs Fail",
	                    pie,
	                    true,
	                    true,
	                    false
	            );

	    chartsPanel.add(
	        new ChartPanel(pieChart)
	    );
	}
	
	@Override
	public void refreshDashboard() {

	    remove(summaryPanel);

	    remove(chartsPanel);

	    add(new JLabel(
	            "Refreshing Dashboard...",
	            SwingConstants.CENTER),
	            BorderLayout.CENTER);

	    revalidate();
	    repaint();

	    loadDashboard();
	    
	}
	
//	public void setDashboardPanelVisible(boolean selection) {
//		
//		setVisible(selection);
//		if(getParent() != null) {
//			getParent().revalidate();
//			getParent().repaint();
//		}
//		
//	}
	
}