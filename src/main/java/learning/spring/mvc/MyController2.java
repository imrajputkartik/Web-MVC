package learning.spring.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyController2 {

	@RequestMapping
	public String grettings() {
		System.out.println("Controller.mygreetings()");
		return "welcome";
	}
	
}
