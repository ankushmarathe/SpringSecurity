package com.user.SpringSecurity.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.user.SpringSecurity.modal.Demo;

public interface DemoRepository extends MongoRepository<Demo, ObjectId>{

	Demo findByName(String name);


}
