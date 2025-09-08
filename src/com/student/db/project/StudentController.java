package com.student.db.project;

public class StudentController {
	StudentDAO dao=new StudentDAO();
	
	public void save(StudentDTO dto) {
		dao.save(dto);
		
	}

}
