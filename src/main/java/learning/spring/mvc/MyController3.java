package learning.spring.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/electronics")
public class MyController3 {

	@RequestMapping
	public String grettings() {
		System.out.println("Controller.mygreetings()");
		return "electronic-home";
	}
	
}
