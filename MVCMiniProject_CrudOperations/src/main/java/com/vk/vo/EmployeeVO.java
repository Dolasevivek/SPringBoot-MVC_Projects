// -------------------   Employee VO class  ------------------
package com.vk.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
public class EmployeeVO {
	
// ----------------  Data Properties  ------------------
  
	private Integer empId;   
	@NonNull
    private String empName;  
	@NonNull
    private String empAddress;   
	@NonNull	
    private String empDesg;  	
	
	private double salary;
	private double  grossSalary;
	private double netSalary;
	
}
