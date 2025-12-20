package learning.spring.mvc.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import learning.spring.mvc.model.Employee;

@Controller
public class EmployeeController {

	Map<Integer, Employee> map = new HashMap<>();
	
	int i = 0;

	@RequestMapping("/")
	public String grettings() {
		System.out.println("Controller.mygreetings()");
		return "employee-form";
	}

	@RequestMapping("/saveEmp")
	public String formData(@ModelAttribute Employee employee, Model model) {
		System.out.println("Controller.formdata()");
		employee.setId(++i);
		map.put(employee.getId(), employee);
		model.addAttribute("emp", employee);
		return "employee-profile";
	}

	@GetMapping("/getEmp/{id}")
	public String formData(@PathVariable("id") int id,Model model) {
       
		Employee employee= map.get(id);
		model.addAttribute("emp", employee);
		return "employee-profile";
	}
}
