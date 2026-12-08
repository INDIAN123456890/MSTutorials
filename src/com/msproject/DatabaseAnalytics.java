package com.msproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.msproject.chatbot.DashboardSummary;

public class DatabaseAnalytics implements DatabaseAnalyticsInterface{

	@Override
	public double getAverage(String subject) {
		// TODO Auto-generated method stub
		//To stop sql injection
		List<String> allowedSubjects = List.of(
		        "english",
		        "math",
		        "science",
		        "soc_studies",
		        "marathi",
		        "hindi"
		    );

		if (subject == null ||
			!allowedSubjects.contains(subject.toLowerCase().trim())) {
		    throw new IllegalArgumentException("Invalid subject name");
		}

		subject = subject.toLowerCase().trim();
		String sql = "SELECT AVG(" + subject + ") FROM students";

		try (Connection conn = DatabaseConnection.getConn();
		    PreparedStatement ps = conn.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery()) {

		    if (rs.next()) {
		    	return rs.getDouble(1);
		    }

		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return 0.0;
		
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
	
	@Override
	public List<TableData> getTopStudents(int limit) {
		// TODO Auto-generated method stub
		List<TableData> students = new ArrayList<>();

	    if (limit <= 0) {
	        return students;
	    }

	    String sql = """
	        SELECT *
	        FROM students
	        ORDER BY (
	            english + math + science +
	            soc_studies + marathi + hindi
	        ) / 6.0 DESC, id ASC
	        LIMIT ?
	        """;

	    try (Connection conn = DatabaseConnection.getConn();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, Math.min(limit, 100));

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                students.add(mapStudent(rs));
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return students;
//		return null;
	}
	
	@Override
	public List<TableData> getFailedStudents() {
		// TODO Auto-generated method stub
		List<TableData> students = new ArrayList<>();

	    String sql = """
	        SELECT *
	        FROM students
	        WHERE english < 35
	           OR math < 35
	           OR science < 35
	           OR soc_studies < 35
	           OR marathi < 35
	           OR hindi < 35
	        ORDER BY id
	        """;

	    try (Connection conn = DatabaseConnection.getConn();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            students.add(mapStudent(rs));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return students;
//		return null;
	}
	
	@Override
	public List<TableData> getStudentsByStandard(String standard) {
		// TODO Auto-generated method stub
		
		List<TableData> students = new ArrayList<>();
		
		if (standard == null || standard.isBlank()) {
		    return students;
		}
		
	    String sql = """
	        SELECT *
	        FROM students
	        WHERE LOWER(std) = LOWER(?)
	        ORDER BY id
	        """;

	    try (Connection conn = DatabaseConnection.getConn();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, standard.trim());

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                students.add(mapStudent(rs));
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return students;
//		return null;
	}
	
	@Override
	public TableData getStudentDetails(String name) {
		// TODO Auto-generated method stub
		
		if (name == null || name.isBlank()) {
		    return null;
		}
		
		String sql = """
		        SELECT *
		        FROM students
		        WHERE LOWER(firstname || ' ' || lastname)
		              LIKE LOWER(?)
		        ORDER BY id
		        LIMIT 1
		        """;

		try (Connection conn = DatabaseConnection.getConn();
			
			PreparedStatement ps = conn.prepareStatement(sql)) {
		    ps.setString(1, "%" + name.trim() + "%");

		    try (ResultSet rs = ps.executeQuery()) {
		    	if (rs.next()) {
		    		return mapStudent(rs);
		        }
		    }

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	@Override
	public List<TableData> getTopperByStandard() {
		// TODO Auto-generated method stub
		
		List<TableData> toppers = new ArrayList<>();
		
		String sql = """
		        SELECT *
		        FROM (
		            SELECT *,
		                   RANK() OVER (
		                       PARTITION BY std
		                       ORDER BY (
		                           english + math + science +
		                           soc_studies + marathi + hindi
		                       ) / 6.0 DESC
		                   ) AS student_rank
		            FROM students
		        ) ranked_students
		        WHERE student_rank = 1
		        ORDER BY std, id
		        """;

		try (Connection conn = DatabaseConnection.getConn();
			PreparedStatement ps = conn.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery()) {

		    while (rs.next()) {
		    	toppers.add(mapStudent(rs));
		    }

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return toppers;
	}
	
	@Override
	public DashboardSummary getDashboardSummary() {
		// TODO Auto-generated method stub
		String sql = """
		        SELECT
		            COUNT(*) AS total_students,

		            AVG(
		                (english + math + science +
		                 soc_studies + marathi + hindi) / 6.0
		            ) AS overall_average,

		            COUNT(*) FILTER (
		                WHERE english >= 35
		                  AND math >= 35
		                  AND science >= 35
		                  AND soc_studies >= 35
		                  AND marathi >= 35
		                  AND hindi >= 35
		            ) AS passed_students,

		            COUNT(*) FILTER (
		                WHERE english < 35
		                   OR math < 35
		                   OR science < 35
		                   OR soc_studies < 35
		                   OR marathi < 35
		                   OR hindi < 35
		            ) AS failed_students,

		            MAX(
		                (english + math + science +
		                 soc_studies + marathi + hindi) / 6.0
		            ) AS highest_marks,

		            MIN(
		                (english + math + science +
		                 soc_studies + marathi + hindi) / 6.0
		            ) AS lowest_marks

		        FROM students
		        """;

		try (Connection conn = DatabaseConnection.getConn();
		    PreparedStatement ps = conn.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery()) {

		if (rs.next()) {
			return new DashboardSummary(
					rs.getInt("total_students"),
		            rs.getDouble("overall_average"),
		            rs.getInt("passed_students"),
		            rs.getInt("failed_students"),
		            rs.getDouble("highest_marks"),
		            rs.getDouble("lowest_marks")
		    );
		}

		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return new DashboardSummary(0, 0, 0, 0, 0, 0);
	}
	
	private TableData mapStudent(ResultSet rs) throws SQLException {

	    return new TableData(
	        rs.getInt("id"),
	        rs.getString("firstname"),
	        rs.getString("lastname"),
	        rs.getString("std"),
	        rs.getInt("english"),
	        rs.getInt("math"),
	        rs.getInt("science"),
	        rs.getInt("soc_studies"),
	        rs.getInt("marathi"),
	        rs.getInt("hindi")
	    );
	    
	}
	
}
