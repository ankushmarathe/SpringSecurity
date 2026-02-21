package com.user.SpringSecurity.controller;

import java.awt.print.Pageable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user.SpringSecurity.DTO.DeptCountDTO;
import com.user.SpringSecurity.modal.Student;
import com.user.SpringSecurity.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private MongoTemplate mongoTemplate;
	
//	@GetMapping("/saveAll")
//	public void saveAll() {
//		List<Student> students = Arrays.asList(
//	            new Student("1", "Alice Johnson", 20, "Computer Science", 3.8, Arrays.asList("Java", "Python", "C++")),
//	            new Student("2", "Bob Smith", 22, "Mechanical Engineering", 3.2, Arrays.asList("MATLAB", "AutoCAD")),
//	            new Student("3", "Carol Lee", 21, "Business Administration", 3.6, Arrays.asList("Management", "Excel", "Communication")),
//	            new Student("4", "David Kim", 23, "Electrical Engineering", 3.5, Arrays.asList("Circuit Design", "C", "Embedded Systems")),
//	            new Student("5", "Eve Turner", 20, "Mathematics", 3.9, Arrays.asList("Data Analysis", "R", "Python")),
//	            new Student("6", "Frank Brown", 19, "Physics", 3.4, Arrays.asList("Quantum Mechanics", "LaTeX", "Python")),
//	            new Student("7", "Grace Miller", 22, "Chemistry", 3.7, Arrays.asList("Organic Chemistry", "Lab Techniques")),
//	            new Student("8", "Henry Davis", 21, "Civil Engineering", 3.3, Arrays.asList("Structural Analysis", "AutoCAD", "Revit")),
//	            new Student("9", "Isabel Garcia", 20, "Biology", 3.6, Arrays.asList("Molecular Biology", "Research", "Lab Techniques")),
//	            new Student("10", "Jack Wilson", 24, "Computer Science", 3.1, Arrays.asList("Java", "Kotlin", "Android Development")),
//	            new Student("11", "Karen Thomas", 23, "Environmental Science", 3.2, Arrays.asList("GIS", "Sustainability", "Data Analysis")),
//	            new Student("12", "Leo Harris", 21, "Electrical Engineering", 3.8, Arrays.asList("Signal Processing", "C++", "Matlab")),
//	            new Student("13", "Mona White", 19, "Economics", 3.9, Arrays.asList("Economic Modeling", "Stata", "Excel")),
//	            new Student("14", "Nick Clark", 20, "Mechanical Engineering", 3.4, Arrays.asList("Thermodynamics", "SolidWorks")),
//	            new Student("15", "Olivia Adams", 22, "Data Science", 3.7, Arrays.asList("Python", "R", "Machine Learning")),
//	            new Student("16", "Paul Baker", 20, "Law", 3.5, Arrays.asList("Legal Research", "Public Speaking", "Critical Thinking")),
//	            new Student("17", "Quincy Wright", 23, "Music", 3.6, Arrays.asList("Piano", "Composition", "Conducting")),
//	            new Student("18", "Rita Hall", 21, "History", 3.8, Arrays.asList("Archival Research", "Writing", "Public Speaking")),
//	            new Student("19", "Sam Young", 22, "Computer Science", 3.2, Arrays.asList("Cloud Computing", "Networking", "Linux")),
//	            new Student("20", "Tina Scott", 20, "Art and Design", 3.9, Arrays.asList("Sketching", "Photoshop", "3D Modeling"))
//	        );
//
//	        studentRepository.saveAll(students);
//	}
	
	@GetMapping("/gpafilter/{gpa}")
	public List<Student> gpafilter(@PathVariable double gpa){
//		Find all students with a GPA greater than 3.5
		List<Student> list=studentRepository.findByGpaGreaterThan(gpa);
		System.out.println(list);
		return list;
	}
	
	@GetMapping("/deptage")
	public ResponseEntity<List<Student>> deptandage(@RequestParam String dept, @RequestParam Integer age){
		List<Student> list=studentRepository.findByDeptAndAge(dept, age);
		if(list.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/skills")
	public ResponseEntity<List<Student>> getskills(@RequestParam List<String> skills){
//		Find students with specific skills (e.g., Java and Spring Boot)
		List<Student> list=studentRepository.findBySkills(skills);
		if(list.size()==0) ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/deptcount")
	public List<DeptCountDTO> getDeptCount() {
		List<DeptCountDTO> hm=studentRepository.findCountByDept();
		System.out.println(hm);
		return hm;
	}
	
	@GetMapping("/startwith/{regx}")
	public List<Student>  getavggpa(@PathVariable String regx) {
//		Find students whose names start with a specific prefix
		List<Student> s=studentRepository.findByNameEndingWith(regx);//findByNameStartingWith()
		return s;
	}
	
	
}
