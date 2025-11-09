package com.study.react.trans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.react.trans.domain.Student;
import com.study.react.trans.repository.StudentRepo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class StudentService {

	@Autowired
	private StudentRepo studentRepo;
	
	public Flux<Student> getStudents(){
		
		return studentRepo.findAll();
	}
	
	public Mono<Student> getStudentById(Integer studentId){
		
		return studentRepo.findById(studentId);
	}
	
	public Mono<Student> register(Student student){
		return studentRepo.save(student);
	}
}
