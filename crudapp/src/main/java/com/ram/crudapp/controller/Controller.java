package com.ram.crudapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ram.crudapp.entity.Student;

@RestController
public class Controller {
	
	@PostMapping("api/students")
	public void saveStudent(@RequestBody Student student) {

}
	
}
