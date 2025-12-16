package learning.spring.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/electronics")
public class MyController3 {

	@RequestMapping(value="/electronics")
	public String grettings() {
		System.out.println("Controller.mygreetings()");
		return "electronic-home";
	}
	
	public String admin() {
		System.out.println("Controller.admin()");
		return "admin";
	}
}
