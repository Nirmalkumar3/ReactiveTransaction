package com.study.react.trans.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.study.react.trans.domain.Student;



public interface StudentRepo extends ReactiveCrudRepository<Student, Integer> {

}
