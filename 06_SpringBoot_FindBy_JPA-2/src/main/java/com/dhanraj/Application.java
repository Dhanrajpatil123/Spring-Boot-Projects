package com.dhanraj;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.dhanraj.entity.Student;
import com.dhanraj.repository.StudentRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Application.class, args);

		StudentRepo stRepo = context.getBean(StudentRepo.class);

		// get student by find by name

		Student st = stRepo.findByName("Dhanraj");
		System.out.println(st);

		
		
		// get student by find by address
		Student st2 = stRepo.findByAddress("dhule");
		System.out.println(st2);

		
		
		// get student data from find-by name and address
		Student st3 = stRepo.findByNameAndAddress("dhanshri", "surat");
		System.out.println("Name and Address --> " + st3);

		
		System.out.println("-----------------------------");
		
		
		// get student data from find-by name OR address
		List<Student> st4 = stRepo.findByNameOrAddress("dhanshri", "surat");
		
		st4.forEach(e -> System.out.println("Name OR Address --> " + e)); 
		
		
		System.out.println("-----------------------------");
		
		// using like operator
		List<Student> st5 = stRepo.findByNameLike("Dhanraj");
		st5.forEach(e -> System.out.println("Name that match with 'Dhanraj' -> "+ e));
		
		
		System.out.println("-----------------------------");
		
		// find by name that start with dhan
		List<Student> st6 = stRepo.findByNameStartingWith("Dhan");
		st6.forEach(e -> System.out.println("Name that starts with 'Dhan' ---> " + e));
		
		
		System.out.println("-----------------------------");
		
		// find by Name that contains 'an'
		List<Student> st7 = stRepo.findByNameContaining("an");
		st7.forEach(e -> System.out.println("Name that contains 'an' ---> " + e));
				
		
		System.out.println("-----------------------------");
		
		// retrive data in descending order by name
		List<Student> st8 = stRepo.findByOrderByNameDesc();
		st8.forEach(e -> System.out.println("Retriving all data by decending order --> " + e));
		
		
		
		System.out.println("-----------------------------");
		
		Boolean st9 = stRepo.existsByName("Dhanraj");
		System.out.println(st9);
		
		
		System.out.println("-----------------------------");
		
		// custom query
		Student st10 = stRepo.getStudentNameAndAddress("Dhanraj", "Surat");
		System.out.println("Custom Query ---> " + st10);
		
		
		System.out.println("-----------------------------");
		
		// custom query
		List<Student> st11 = stRepo.searchName("dhanraj");
		st11.forEach(e -> System.out.println("Custom query for searching name ---> " + e));
		
		
		
		System.out.println("-----------------------------");
		
		// custom query
//		List<Student> st12 = stRepo.getByNameOrAddress("Dhanraj", "Surat");
//		st12.forEach(e -> System.out.println("Custome query --->"+e));
		
		
		
		
		
		
		
		System.out.println("-----------------------------Pagination----------------------------------");
		
		Sort sort = Sort.by("name").ascending();   // descending
		
		List<Student> listSortedStudent = stRepo.findAll(sort);
		
		System.out.println("---------------Sorting Details---------------");
		
		listSortedStudent.forEach(e -> System.out.println(e));
		
		System.out.println("-------------------------------------");
		
		
		
		Pageable pageable = PageRequest.of(0, 3, sort);   // 0 -> means page number | 2 -> means how much item you want to display on that page
		Page<Student> page= stRepo.findAll(pageable);
		
		page.get().forEach(e -> System.out.println(e));
		
		System.out.println("Size -> "+ page.getSize());
		System.out.println("Pages -> "+ page.getTotalPages());
		System.out.println("Element -> "+page.getTotalElements());
		
		
		
	}

}
