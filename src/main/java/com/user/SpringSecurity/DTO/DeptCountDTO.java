package com.user.SpringSecurity.DTO;

import java.util.List;
import java.util.Map;

import com.user.SpringSecurity.modal.Student;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DeptCountDTO {

	private String _id;
	private List<String> name;
	private Long count;
	private List<Integer> age;
	private List<Double> gpa;
	
}
