//Employee Mgmt Serviceimpl.java
package com.vk.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vk.entity.EmployeeEntity;
import com.vk.error.EmployeeNotFoundException;
import com.vk.repository.iEmployeeRepository;
import com.vk.vo.EmployeeVO;

@Service
public class EmployeeMgmtServiceIMPL implements iEmployeeMgmtService {
// creating repository	object	
	@Autowired
	private iEmployeeRepository empRepo;
	@Override
	public List<EmployeeVO> showAllEmployees() {

// ================   Showing  All Employees  ================
// using repository	object	
	List<EmployeeEntity> listEntities= empRepo.findAll();
	
	// converting list entities to list VO
	List<EmployeeVO> listVO =new ArrayList();
	listEntities.forEach(entity->{
		EmployeeVO vo=new EmployeeVO();
		BeanUtils.copyProperties(entity, vo);
		vo.setGrossSalary(vo.getSalary()+vo.getSalary()*0.5);
		vo.setNetSalary(vo.getGrossSalary()+vo.getGrossSalary()*0.2);
		listVO.add(vo);
	});
		return listVO;
	}
	
// =============== Inserting Employee Records	===============
	@Override
	public String registerEmployee(EmployeeVO empVO) {
// Converting Vo class object to entity class object	
		EmployeeEntity empEntity=new EmployeeEntity();
		BeanUtils.copyProperties(empVO, empEntity);
		empEntity.setCreatedBy(System.getProperty("user.name"));
// use repository object
		   int  idval = empRepo.save(empEntity).getEmpId();
		   return "Employee Registered SuccessFully with Id"+idval;
	}
//================ Selecting Employee Record By id ==============
	public EmployeeVO showEmployeeByid(int id) {
	// use repo
		EmployeeEntity empEntity = empRepo.findById(id).orElseThrow(()->new EmployeeNotFoundException("Invalid Id"));
		// copy entity object to Vo object
		EmployeeVO empVO=new EmployeeVO();
		BeanUtils.copyProperties(empEntity, empVO);
		
		return empVO;
	}
//================ Editing Employee Data by Id ================== 
	@Override
	public String editEmployee(EmployeeVO empVO) {
		// load the object
		EmployeeEntity empEntity = empRepo.findById(empVO.getEmpId()).orElseThrow(()->new EmployeeNotFoundException("Invalid Id"));
		
		// copy VO Object data to entity object data
		
		BeanUtils.copyProperties(empVO,empEntity );
		empEntity.setUpdatedBy(System.getProperty("user.name"));
		// update the object		
		empRepo.save(empEntity);
		return empVO.getEmpId()+" Employee Data is Updated";
	}

	//============= Delete Employee by id ================
	@Override
	public String removeEmployeeByid(int id) {
		// load the object
				EmployeeEntity empEntity = empRepo.findById(id).orElseThrow(()->new EmployeeNotFoundException("Invalid Id"));
				// use Repo
				empRepo.deleteById(id);
		 
			
		return id+" Employee Record is Deleted";
	}

}
