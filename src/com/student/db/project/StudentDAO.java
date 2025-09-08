package com.student.db.project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class StudentDAO {
	//private Map<Long,StudentDTO> accountMap = new HashMap<>();
	public void save(StudentDTO dto) {
		
		String sql="insert into student values(?,?,?,?)";
	
			try {
				Connection connection =DBconnection.getConnection();
				PreparedStatement ps=connection .prepareStatement(sql);
				
				ps.setLong(1,dto.getId());
				ps.setString(2, dto.getName());
				ps.setDouble(3, dto.getEnglishmarks());
				ps.setDouble(4, dto.getMathsmarks());
				
				ps.executeUpdate();//it performs commit operation line 
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		
		//accountMap.put(dto.getId(), dto);
		//System.out.println("A new accout is created ");
		
		
	}

}
