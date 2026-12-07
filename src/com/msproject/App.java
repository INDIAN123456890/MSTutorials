package com.msproject;

import javax.swing.SwingUtilities;
import com.formdev.flatlaf.FlatLightLaf;

public class App {

	public static void main(String[] args) {
		
		FlatLightLaf.setup();
		SwingUtilities.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				new MainFrame();
			}
		});
	}
}
