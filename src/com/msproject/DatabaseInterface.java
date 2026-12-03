package com.msproject;

import java.sql.ResultSet;
import java.util.List;

import javax.swing.table.DefaultTableModel;

public interface DatabaseInterface {
	
	public boolean insert(List<TableData> td);
	public void update(List<TableData> td);
	public void display(DefaultTableModel model);
	public boolean delete(List<Integer> ids);
	
}
