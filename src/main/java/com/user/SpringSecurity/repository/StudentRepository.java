package com.user.SpringSecurity.repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.user.SpringSecurity.DTO.DeptCountDTO;
import com.user.SpringSecurity.modal.Student;

public interface StudentRepository extends MongoRepository<Student, String> {

	@Query("{'gpa': {'$lt': ?0}}")
	List<Student> findByGpaGreaterThan(double gpa);

	@Query("{'department': ?0, 'age': {'$gt': ?1} }")
	List<Student> findByDeptAndAge(String dept, Integer age);
	
	@Query("{ 'skills': { '$all': ?0 } }")//$all for all and $in for at least a single match
	List<Student> findBySkills(List<String> skills);
	
	@Aggregation(pipeline = {
		    "{ $group: { _id: '$department', name:{ '$push': '$name'}, count:{ '$sum':1 }, age:{ '$push': '$age' }, gpa:{ '$push': '$gpa' } } }"
		})
	List<DeptCountDTO> findCountByDept();

//	@Query("{ 'name': { '$regex': '^?0' } }") ^ for prefix || $ for sufix || none of them will check if name contains a substring
	List<Student> findByNameEndingWith(String prefix);
	
//	Page<Student> findByDepartment(String department, Pageable pageable);

}
