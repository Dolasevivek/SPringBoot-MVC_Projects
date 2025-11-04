package com.vk.cotroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ShowHomeController {
	
@RequestMapping("")
	public String displayHomePage()
	{
	     
			return "welcome";
	}
}
