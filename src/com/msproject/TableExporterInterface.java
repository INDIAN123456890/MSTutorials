package com.msproject;

import java.io.File;
import javax.swing.JTable;

public interface TableExporterInterface {
	
	public void exportTable(JTable table, File file, String format);

}