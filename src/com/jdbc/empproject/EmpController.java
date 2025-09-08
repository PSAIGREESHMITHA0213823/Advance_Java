package com.jdbc.empproject;

public class EmpController {
	EmpDAO dao=new EmpDAO();

	

	public void showAccount(long id) {
		dao.showAccount(id);
	}

	public boolean duplicateAccount(long id) {
		
		return dao.dupliacteAccount(id);
	}

	public void createAccount(long id, String name, double salary) {
		dao.createAccount(id, name, salary);
		
	}

	public void listAll() {
		dao.listAll();
		
	}

	

}
