package com.user.SpringSecurity.modal;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

@Document(collection="demo1")
public class Demo {

	@Id
	private ObjectId id;
	@Indexed(unique = true)
	@NonNull
	private String name;
	@NonNull
	private String pass;
	public Demo(ObjectId id, String name, String pass) {
		super();
		this.id = id;
		this.name = name;
		this.pass = pass;
	}
	public ObjectId getId() {
		return id;
	}
	public void setId(ObjectId id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	@Override
	public String toString() {
		return "Demo [id=" + id + ", name=" + name + ", pass=" + pass + "]";
	}
	
	
	
	
}
