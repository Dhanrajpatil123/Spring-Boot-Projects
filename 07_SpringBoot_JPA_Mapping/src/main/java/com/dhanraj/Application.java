package com.dhanraj;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.dhanraj.entity.Address;
import com.dhanraj.entity.Category;
import com.dhanraj.entity.Employee;
import com.dhanraj.entity.Mobile;
import com.dhanraj.entity.Product;
import com.dhanraj.repository.AddressRepo;
import com.dhanraj.repository.CategoryRepo;
import com.dhanraj.repository.EmployeeRepo;
import com.dhanraj.repository.MobileRepo;
import com.dhanraj.repository.ProductRepo;

@SpringBootApplication
public class Application implements CommandLineRunner {

	@Autowired
	private EmployeeRepo empRepo;

	@Autowired
	private MobileRepo mobRepo;

	
	@Autowired
	private AddressRepo addRepo;
	
	
	@Autowired
	private ProductRepo pRepo;
	
	
	@Autowired
	private CategoryRepo cateRepo;
	
	
	
	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub

		
//		Employee emp = new Employee(); 
//		emp.setEmpName("Dhanshri");
//		
//		Mobile mb = new Mobile(); 
//		mb.setMobileName("Iphone 14");
//		
//		mb.setEmp(emp); 
//		emp.setMobile(mb);
//		
//		// save data in database empRepo.save(emp); mobRepo.save(mb);
//		
//		System.out.println("Save successfully"); 

		
		
		// Fetch data from database
//		Employee emp = empRepo.findById(1).get();
//		System.out.println("Id -> " + emp.getId());
//		System.out.println("Name -> " + emp.getEmpName());
//		System.out.println("Mobile -> " + emp.getMobile().getMobileName());
		
		
		// oneToMany manyToOne
//		Employee emp = new Employee();
//		emp.setEmpName("Dhanraj");
//		
//		Address add1 = new Address();
//		add1.setAddress("Surat");
//		add1.setType("Permant address");
//		add1.setEmp(emp);
//		
//		
//		Address add2 = new Address();
//		add2.setAddress("Pune");
//		add2.setType("Current address");
//		add2.setEmp(emp);
//		
//		
//		List<Address> addList = Arrays.asList(add1, add2);
//		emp.setAddress(addList);
//		
//		empRepo.save(emp);
//		System.out.println("Save Success");
		
		
		
//		Employee emp = empRepo.findById(2).get();
//		
//		System.out.println("Empoyee Name -> " + emp.getEmpName());
//		emp.getAddress().forEach(e -> System.out.println(e.getAddress() + " " + e.getType()));
		
		
		
//		Address ad = addRepo.findById(53).get();
//		System.out.println("Address -> " + ad.getAddress());
//		System.out.println("Emp Name -> " + ad.getEmp().getEmpName());
		
		
		
		
	// manyToMany ------->
		
//		Product p1 = new Product();
//		p1.setProductName("Computer");
//		
//		Product p2 = new Product();
//		p2.setProductName("Iphone 14");
//		
//		Product p3 = new Product();
//		p3.setProductName("TV");
//		
//		
//		Category ca1 = new Category();
//		ca1.setCategoryName("Electronics");
//		
//		Category ca2 = new Category();
//		ca2.setCategoryName("Mobile");
//		
//		
//		
//		
//		
//		
//		ca1.getProducts().add(p1);
//		ca1.getProducts().add(p2);
//		ca1.getProducts().add(p3);
//		
//		
//		ca2.getProducts().add(p2);
//		ca2.getProducts().add(p3);
//		
//		
//		
//		p1.getCategories().add(ca1);
//		p2.getCategories().add(ca1);
//		p3.getCategories().add(ca1);
//		
//		
//		p2.getCategories().add(ca2);
//		p3.getCategories().add(ca2);
//		
//		
//		
//		cateRepo.save(ca1);
//		cateRepo.save(ca2);
//		
//		
//		System.out.println("Save Success.......");
		
		
		
//		Category ca = cateRepo.findById(102).get();
//		System.out.println(ca);
//		ca.getProducts().forEach(e -> System.out.println(e.getProductName()));
//		
		Product p = pRepo.findById(59).get();
		System.out.println(p.getProductName());
		p.getCategories().forEach(e -> System.out.println(e.getCategoryName()));
		
		
	}

}
