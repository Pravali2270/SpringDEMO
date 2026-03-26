package com.DEMO.SpringDEMO;

import com.DEMO.SpringDEMO.repo.SalaryInterface;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDemoApplication.class, args);

		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("applicationContext.xml");

		Employee emp1=(Employee)context.getBean("employee");
		Employee emp2=(Employee)context.getBean("employee");


		System.out.println("Singleton Check: ");
		System.out.println("emp1 hash: " + emp1.hashCode());
		System.out.println("emp2 hash: " + emp2.hashCode());


		Department d1 = (Department) context.getBean("department");
		Department d2 = (Department) context.getBean("department");


		System.out.println("Prototype Check:");
		System.out.println("dept1 hash: " + d1.hashCode());
		System.out.println("dept2 hash: " + d2.hashCode());




		System.out.println("=== Fetching Beans ===");
		SalaryInterface service=(SalaryInterface)context.getBean("salaryInterface");
		service.calculateSalary();
		context.close();

	}
}
