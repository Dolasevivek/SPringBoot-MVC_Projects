package com.vk.service;

import java.util.List;

import com.vk.vo.EmployeeVO;

public interface iEmployeeMgmtService {
 
	public  List<EmployeeVO> showAllEmployees();
	public String registerEmployee(EmployeeVO empVO);
	public EmployeeVO showEmployeeByid(int id);
	public String editEmployee(EmployeeVO empVO);
	public String removeEmployeeByid(int id);
}
