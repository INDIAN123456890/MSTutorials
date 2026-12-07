package com.msproject.customization;

import java.awt.Window;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

public class ThemeManager {
	
	private boolean darkMode = false;
	private final ThemeColorsInterface tci;
	
	public ThemeManager(ThemeColorsInterface tci) {
		this.tci = tci;
	};
	
	public void setDarkMode(boolean dark) {
		if (!SwingUtilities.isEventDispatchThread()) {
			SwingUtilities.invokeLater(() -> {
				setDarkMode(dark);
				return;
			});
		}
		
		try {
			if(dark) {
				UIManager.setLookAndFeel(new FlatDarkLaf());
//				tci.applyDarkTheme();
			}
			else {
				UIManager.setLookAndFeel(new FlatLightLaf());
//				tci.applyLightTheme();
			}
			darkMode = dark;
			
			// Iterating through all windows to update all sections of the app
			for(Window windows : Window.getWindows()) {
				
				SwingUtilities.updateComponentTreeUI(windows);
				windows.invalidate();
				windows.validate();
				windows.repaint();
				
			}
			
		}catch(UnsupportedLookAndFeelException ex) {
			ex.printStackTrace();
		}
		
	}
	
	public boolean isDark() {
		return darkMode;
	}
	
	public void toggleTheme() {
		setDarkMode(!darkMode);
	}
	
}
