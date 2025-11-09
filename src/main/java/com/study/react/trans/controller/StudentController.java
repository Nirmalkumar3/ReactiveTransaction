package com.study.react.trans.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.react.trans.domain.Student;
import com.study.react.trans.service.StudentService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;

	@GetMapping("/all")
	public Flux<Student> getAllStudents() {
		return studentService.getStudents();
	}
	
	@GetMapping("/id/{id}")
	public Mono<Student> getAllStudents(@PathVariable Integer studentId) {
		return studentService.getStudentById(studentId);
	}
	
	@PostMapping("/create")
	public Mono<Student> register(@RequestBody Student student) {
		return studentService.register(student);
	}
	
	
}
