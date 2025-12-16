package learning.spring.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/footwear")
public class MyController {

	@RequestMapping
	public String grettings() {
		System.out.println("Controller.mygreetings()");
		return "footwear-home";
	}

	
	public String admin() {
		System.out.println("Controller.admin()");
		return "admin";
	}

}
