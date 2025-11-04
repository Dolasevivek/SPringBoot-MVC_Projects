// employee not found exception
package com.vk.error;

public class EmployeeNotFoundException extends RuntimeException {
  public EmployeeNotFoundException()
  {
	  
  }
  
  public EmployeeNotFoundException(String msg)
  {
	  super (msg);
  }
}
