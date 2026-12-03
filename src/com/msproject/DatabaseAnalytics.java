package com.msproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseAnalytics implements DatabaseAnalyticsInterface{

	@Override
	public double getAverage(String subject) {
		// TODO Auto-generated method stub
		
		String sql = "select AVG("+subject+") from students";
		try (Connection conn = DatabaseConnection.getConn();
				PreparedStatement smt = conn.prepareStatement(sql);
				ResultSet res = smt.executeQuery()){
			
			if(res.next()) {
	            return res.getDouble(1);
	        }
			
		} catch(Exception ex) {
			 ex.printStackTrace();
		}
		
		return 0;
	}
//
	@Override
	public int getStudentCount() {
		// TODO Auto-generated method stub
		String sql = "select count(*) from students";
		try (Connection conn = DatabaseConnection.getConn();
				PreparedStatement smt = conn.prepareStatement(sql);
				ResultSet res = smt.executeQuery()){
			
			if(res.next()) {
	            return res.getInt(1);
	        }
			
		} catch(Exception ex) {
			 ex.printStackTrace();
		}
		return 0;
	}

	@Override
	public int getPassCount() {
		// TODO Auto-generated method stub
		
		String sql = 	"""
						select count(*) 
						from students 
						where english >= 35
						AND math >= 35
						AND science >= 35
						AND soc_studies >= 35
						AND marathi >= 35
						AND hindi >= 35
						""";

		try (Connection conn = DatabaseConnection.getConn();
				PreparedStatement smt = conn.prepareStatement(sql);
				ResultSet res = smt.executeQuery()){
			
			if(res.next()) {
	            return res.getInt(1);
	        }
			
		} catch(Exception ex) {
			 ex.printStackTrace();
		}
		
		return 0;
	}

	@Override
	public int getFailCount() {
		// TODO Auto-generated method stub
		String sql = 	"""
				select count(*) 
				from students 
				where english < 35
				OR math < 35
				OR science < 35
				OR soc_studies < 35
				OR marathi < 35
				OR hindi < 35
				""";

		try (Connection conn = DatabaseConnection.getConn();
				PreparedStatement smt = conn.prepareStatement(sql);
				ResultSet res = smt.executeQuery()){
			
			if(res.next()) {
		        return res.getInt(1);
		    }
			
		} catch(Exception ex) {
			 ex.printStackTrace();
		}
		
		return 0;
		
//		return Math.max(
//		        0,
//		        getStudentCount() - getPassCount()
//		    );
	}
	@Override
	public double getTopperPercentage() {
		// TODO Auto-generated method stub
	    String sql = """
	    		      SELECT (
	    		      	(english +
	    		        math +
	                    science +
	                    soc_studies +
	                    marathi +
	                    hindi) / 6.0
	    		      )AS percentage
	    		 	  FROM students
	    		 	  ORDER BY percentage DESC
	    		 	  LIMIT 1
	    			 """;

	        try(Connection conn = DatabaseConnection.getConn();
	        		PreparedStatement pst = conn.prepareStatement(sql);
	        		ResultSet rs = pst.executeQuery()) {

	            if(rs.next()) {
	                return rs.getDouble(1);
	            }

	        } catch(Exception ex) {
	            ex.printStackTrace();
	        }

		return 0;
	}
	@Override
	public String getTopperName() {
		// TODO Auto-generated method stub
		String sql = """
		        SELECT firstname, lastname
		        FROM students
		        WHERE (
		            english +
		            math +
		            science +
		            soc_studies +
		            marathi +
		            hindi
		        ) = (
		            SELECT MAX(
		                english +
		                math +
		                science +
		                soc_studies +
		                marathi +
		                hindi
		            )
		            FROM students
		        )
		        """;
			
		StringBuilder toppers = new StringBuilder();
		
		try (Connection conn = DatabaseConnection.getConn();
		    	PreparedStatement pst = conn.prepareStatement(sql);
		    	ResultSet rs = pst.executeQuery()) {

				while (rs.next()) {
		            if (toppers.length() > 0) {
		                toppers.append(", ");
		            }
	
		            toppers.append(rs.getString("firstname"))
		                   .append(" ")
		                   .append(rs.getString("lastname"));

		        }

		 } catch (Exception ex) {
		        ex.printStackTrace();
		 }

		 return toppers.length() > 0 ? toppers.toString() : "N/A";
	}

}
