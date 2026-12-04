package com.msproject;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class TableImageExporter implements TableExporterInterface{

	@Override
	public void exportTable(JTable table, File file, String format) {
		// TODO Auto-generated method stub
		try {
			
			if (table == null || table.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No student records available to export!");
                return;
            }

			int width = 0;

			for (int i = 0; i < table.getColumnCount(); i++) {
			    width += table.getColumnModel().getColumn(i).getWidth();
			}

			int height = table.getTableHeader().getPreferredSize().height;

			for (int i = 0; i < table.getRowCount(); i++) {
			    height += table.getRowHeight(i);
			}

			if (width <= 0 || height <= 0) {
			    throw new IllegalStateException("Invalid table dimensions!");
			}

			// Create image
			BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

			Graphics2D g2 = image.createGraphics();

			g2.setColor(Color.WHITE);
			g2.fillRect(0, 0, width, height);

			// Draw table header
			table.getTableHeader().setSize(width, table.getTableHeader().getPreferredSize().height);
			table.getTableHeader().paint(g2);

			// Draw table rows
			g2.translate(0, table.getTableHeader().getHeight());

			table.setSize(width, table.getHeight());
			table.paint(g2);
			g2.dispose();
			
			ImageIO.write(image, format, file);
			JOptionPane.showMessageDialog(table, "Student Report Created", "Report Creation Message", JOptionPane.INFORMATION_MESSAGE, null);
		
		} catch(Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(table, "Student Report Not Created", "Report Creation Message", JOptionPane.ERROR_MESSAGE, null);
		}
		
	}

}