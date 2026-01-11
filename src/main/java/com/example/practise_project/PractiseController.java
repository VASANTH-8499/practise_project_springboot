package com.example.practise_project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/PractiseController")

public class PractiseController {
	@GetMapping("/bookMyGame")
	public String bookMyGame() {
		return "your game is booked sucessfully...!";
	}
	@GetMapping("/multiplication")
	public int  multiplication(int a,int b) {
	return 10*89;
	}
	@GetMapping("/add")
	public int add(@RequestParam int a, @RequestParam int b) {
	    return a + b;
	}
	@GetMapping("/sub")
	public int sub() {
	    return 100-89;
	}
	@PostMapping("/multiply")
    public int multiply(@RequestParam int a, @RequestParam int b) {
        return a * b;
    }
	@GetMapping("/square/{num}")
	public int square(@PathVariable int num) {
	    return num * num;
	}
	@PostMapping("/student")
	public String student(@RequestBody  String student) {
	    return "Student saved: " + student;
	}
	}
