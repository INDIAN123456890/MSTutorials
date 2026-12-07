package com.msproject.customization;

import java.awt.Color;
import javax.swing.UIManager;

public class ThemeColors implements ThemeColorsInterface{
	
	public ThemeColors() {};
	
	@Override
	public void applyLightTheme() {

		UIManager.put("Panel.background", new Color(245, 247, 250));
	    UIManager.put("Label.foreground", new Color(40, 40, 40));

	    UIManager.put("Button.background", new Color(230, 235, 245));
	    UIManager.put("Button.foreground", new Color(35, 35, 35));

	    UIManager.put("Table.background", Color.WHITE);
	    UIManager.put("Table.foreground", new Color(40, 40, 40));
	    UIManager.put("Table.selectionBackground", new Color(190, 215, 245));
	    UIManager.put("Table.selectionForeground", Color.BLACK);

	    UIManager.put("TableHeader.background", new Color(225, 230, 238));
	    UIManager.put("TableHeader.foreground", new Color(35, 35, 35));

	    UIManager.put("Component.borderColor", new Color(210, 215, 225));
	    
	}
	
	@Override
	public void applyDarkTheme() {

        UIManager.put("Panel.background", new Color(35, 39, 47));
        UIManager.put("Label.foreground", new Color(230, 230, 230));

        UIManager.put("Button.background", new Color(55, 60, 70));
        UIManager.put("Button.foreground", Color.WHITE);

        UIManager.put("Table.background", new Color(40, 44, 52));
        UIManager.put("Table.foreground", Color.WHITE);
        UIManager.put("Table.selectionBackground", new Color(65, 90, 125));
        UIManager.put("Table.selectionForeground", Color.WHITE);

        UIManager.put("TableHeader.background", new Color(50, 55, 65));
        UIManager.put("TableHeader.foreground", Color.WHITE);

        UIManager.put("Component.borderColor", new Color(75, 80, 90));
    
	}

}
