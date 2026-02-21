package com.user.SpringSecurity.modal;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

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
@Document(collection = "student")
public class Student {

    @Id
    private String id;
    private String name;
    private int age;
    private String department;
    private double gpa;
	private List<String> skills;
   
}
