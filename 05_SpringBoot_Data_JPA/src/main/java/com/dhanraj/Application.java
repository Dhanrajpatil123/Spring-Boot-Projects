package com.dhanraj;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.dhanraj.entities.Student;
import com.dhanraj.repository.StudentRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(Application.class, args);
		
		StudentRepo stRepo = context.getBean(StudentRepo.class);
		
		
//		Student st = new Student();
//		st.setName("Dhanraj");
//		st.setAddress("India");
		
		
//		stRepo.save(st);  // It used for storing or saving data in database
		
		
//		List<Student> list = (List<Student>) stRepo.findAll();
//		
//		list.forEach(student -> System.out.println(st));
//		
		
		Student st = stRepo.findById(1).get();
		System.out.println("find -> " + st);
		
		
//		st.setName("Dhanraj");
//		st.setAddress("Surat");
//		Student studentUpdate =  stRepo.save(st);
//		System.out.println("updated data ->" + studentUpdate);
//		System.out.println("updated data");
		
		
		// for delete something
		stRepo.delete(st);
		System.out.println("delete successfully");
		
	}

}
