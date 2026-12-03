package com.msproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Database implements DatabaseInterface {
	
	private MainFrame frame;
	public Database() {
		new DatabaseConnection();
	}

	@Override
	public boolean insert(List<TableData> td) {
		// TODO Auto-generated method stub

		if (td == null || td.isEmpty()) {
	        JOptionPane.showMessageDialog(
	            null , "No data available to insert!", "ERROR!", JOptionPane.ERROR_MESSAGE
	        );
	        return false;
	    }
		
		String sql = "INSERT INTO students(firstName, lastName, std, english, math, science, soc_studies, marathi, hindi) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
        try (Connection con = DatabaseConnection.getConn();
             PreparedStatement pst = con.prepareStatement(sql)) {

//            if (con == null) {
//            	JOptionPane.showMessageDialog(null, new SQLException("Database connection failed!"));
//                throw new SQLException("Database connection failed");
//            }
            
            for (TableData current: td) {
//	            pst.setInt(1, current.getId());
	            pst.setString(1, current.getFirstName());
	            pst.setString(2, current.getLastName());
	            pst.setString(3, current.getStd());
	            pst.setInt(4, current.getEngMarks());
	            pst.setInt(5, current.getMathMarks());
	            pst.setInt(6, current.getSciMarks());
	            pst.setInt(7, current.getSocMarks());
	            pst.setInt(8, current.getMarMarks());
	            pst.setInt(9, current.getHinMarks());
	            pst.addBatch();
            }
            pst.executeBatch();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
	}

	@Override
	public void update(List<TableData> td) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void display(DefaultTableModel model) {
//		 TODO Auto-generated method stub
		
		String sql = "Select * from students";
		
		try (Connection conn = DatabaseConnection.getConn();
	             PreparedStatement pst = conn.prepareStatement(sql)) {
			
			ResultSet res = pst.executeQuery();
			
			if (!res.next()) {

			    JOptionPane.showMessageDialog(
			        null,
			        "Database is empty!",
			        "ERROR!",
			        JOptionPane.ERROR_MESSAGE
			    );

			    return;
			}
			
			ResultSetMetaData meta = res.getMetaData();
			int columnCount = meta.getColumnCount();
			
			model.setColumnCount(0);
			model.setRowCount(0);
			
			for(int i = 1; i <= columnCount; i++) {
				model.addColumn(meta.getColumnName(i));
			}
			
			do {
				Object[] row = new Object[columnCount];
				for(int i = 1; i <= columnCount; i++) {
					row[i-1] = res.getObject(i);
				}
				model.addRow(row);
			}
			while(res.next()); // if(!res.next()) is taking the cursor from row 0 to row 1 so row 1 should not get excluded from processing
			
			JOptionPane.showMessageDialog(null, "Data added to the table from the database");
			
		} catch(Exception ex) {
			ex.printStackTrace();
			return;
		}
	}

	@Override
	public boolean delete(List<Integer> ids) {

	    if (ids == null || ids.isEmpty()) {
	        return false;
	    }

	    String sql = "DELETE FROM students WHERE id = ?";

	    try (Connection con = DatabaseConnection.getConn();
	         PreparedStatement pst = con.prepareStatement(sql)) {

	        con.setAutoCommit(false);

	        try {
	            for (Integer id : ids) {
	                pst.setInt(1, id);
	                pst.addBatch();
	            }

	            pst.executeBatch();
	            con.commit();

	            return true;

	        } catch (SQLException ex) {
	            con.rollback();
	            throw ex;
	        }

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	        return false;
	    }
	}
	
}