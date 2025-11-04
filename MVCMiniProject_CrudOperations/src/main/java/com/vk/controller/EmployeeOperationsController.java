package com.vk.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.vk.service.iEmployeeMgmtService;
import com.vk.vo.EmployeeVO;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class EmployeeOperationsController {
	@Autowired
	private iEmployeeMgmtService empService;
	
// ===============  Home Page ==============	
	
	@GetMapping("/")
	public String showHomePage()
	{
		// return lvn
		return "welcome";
		
	}
	
// ============== Report Page ===============
	
	@GetMapping("/report")
	public String showReport(Map<String ,Object>map)
	{
		try {
		System.out.println("EmployeeOperationsController.showReport()");
		// use service
		List<EmployeeVO> listVo=empService.showAllEmployees();
		
		// Keep the result in model attribute
		
		map.put("empList", listVo);
		// return lvn
		return "show_report";
		}catch(Exception e)
		{
			map.put("resultMsg", e.getMessage());
			return "show_report";
		}
	}
	
// ============== Register Page ===============
	
		@GetMapping("/register")//--------->get
		public String showAddEmployeeFormPage(@ModelAttribute("emp")EmployeeVO empVO)
		{
			try {
			System.out.println("EmployeeOperationsController.showAddEmployeeFormPage()");
			// use service
			List<EmployeeVO> listVo=empService.showAllEmployees();
			
			// Keep the result in model attribute	
			
			return "register";
			}catch(Exception e){
				 return "error";
			}
		}	
		/*@PostMapping("/register")	// ------ > Post 
		public String processAddEmployeeFormSubmission(Map<String,Object>map,@ModelAttribute("emp")EmployeeVO empVO) {
		    System.out.println("EmployeeOperationsController.processAddEmployeeFormSubmission()");
			// use Service
			String resultMsg = empService.registerEmployee(empVO);
			//List<EmployeeVO> listVO = empService.showAllEmployees();
			// Keep the results in model Attribute
        //  map.put("empList", listVO);
          map.put("Result Msg",resultMsg);
          return "redirect:report"; //------> Redirect 
		}*/
		
		@PostMapping("/register")	// ------ > Post 
		public String processAddEmployeeFormSubmission(RedirectAttributes attrs,@ModelAttribute("emp")EmployeeVO empVO) {
		  try {
			System.out.println("EmployeeOperationsController.processAddEmployeeFormSubmission()");
			// use Service
			String resultMsg = empService.registerEmployee(empVO);
		
			// Keep the results in model Attribute
         attrs.addFlashAttribute("result msg",resultMsg);
        // return LVN
          return "redirect:report"; //------> Redirect 
		  }catch(Exception e)
		  {
			  attrs.addFlashAttribute("resultMessage",e.getMessage());
			  return "redirect:report";
		  }
		}
		
		/*@PostMapping("/register")	// ------ > Post 
		public String processAddEmployeeFormSubmission(HttpSession ses,@ModelAttribute("emp")EmployeeVO empVO) {
		    System.out.println("EmployeeOperationsController.processAddEmployeeFormSubmission()");
			// use Service
			String resultMsg = empService.registerEmployee(empVO);
		
			// Keep the results in model Attribute
      ses.setAttribute("resultMsg", resultMsg);
        // return LVN
          return "redirect:report"; //------> Redirect 
		}*/
		
// ===========   Edit Employee Form ==============
		
@GetMapping("/edit")		// edit employee form launching page
public String showEditEmployeeFormPage(@ModelAttribute("emp")EmployeeVO empVO,
		@RequestParam("no")int no) {
	// use Service
	EmployeeVO empVO1 = empService.showEmployeeByid(no);
// copy empVO1 object data to empVO Object
	BeanUtils.copyProperties(empVO1, empVO);
	// return LVN
	return  "edit";
}
@PostMapping("/edit")//----- (p)
public String editEmployee(@ModelAttribute("emp")EmployeeVO vo, RedirectAttributes attrs) {
try {
	// use service method
	String msg = empService.editEmployee(vo);
	// keep result in flash Attribute
	attrs.addFlashAttribute("resultMsg", msg);
	//redirect the attribute
	return "redirect:report"; //-----(R)
}catch(Exception e) {
	attrs.addFlashAttribute("errorMsg",e.getMessage());
	return "redirect:report";
}
}

//=================  Deleting Record  ================
@GetMapping("/delete")
public String removeEmployee(@RequestParam("no")int no,RedirectAttributes attrs) {
try {
	// use Service
	String msg=empService.removeEmployeeByid(no);
	//keep result as flashAttributes
	attrs.addFlashAttribute("resultMsg",msg);
	//redirect the request
	return "redirect:report";
}catch(Exception e) {
  attrs.addAttribute("resultMsg","Problem In Delete Operation");
  return "redirect:report";
}
}
}
