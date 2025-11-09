package com.study.react.trans.domain;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
@Table(name = "TB_STUDENT_DETAILS")
public class Student {

	@Id
	@Column(value = "ID")
	private Integer id;
	
	@Column(value = "NAME")
	private String studentName;
	
	@Column(value = "GROUP_NAME")
	private String group;
	
	@Column(value = "AGE")
	private Integer age;
}
