package com.jdbc.empproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmpDAO {
	private Map<Long,EmpDTO> accountMap = new HashMap<>();
	

	public void createAccount(long id, String name, double salary) {
		EmpDTO dto=new EmpDTO(id,name,salary);
		accountMap.put(dto.getId(),dto);
	}

	public void showAccount(long id) {
		
		
	}

	public boolean dupliacteAccount(long id) {
		return accountMap.containsKey(id);
	}

	public void listAll() {
		List<EmpDTO> al=new ArrayList<>(accountMap.values());
		for(EmpDTO id:al)
		{
			System.out.println(id);
		}
		
	}
	

}
