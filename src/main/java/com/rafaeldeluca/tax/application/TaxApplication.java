package com.rafaeldeluca.tax.application;

import com.rafaeldeluca.tax.entities.Employee;
import com.rafaeldeluca.tax.services.BrazilianSalaryService;
import com.rafaeldeluca.tax.services.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan({"com.rafaeldeluca"})
@SpringBootApplication
public class TaxApplication implements CommandLineRunner {

	@Autowired
	private SalaryService salaryService;

	@Autowired
	private BrazilianSalaryService brazilianSalaryService;

	/*
	public TaxApplication(SalaryService salaryService, BrazilianSalaryService brazilianSalaryService) {
		this.salaryService = salaryService;
		this.brazilianSalaryService = brazilianSalaryService;
	}
	*/

	public static void main(String[] args) {

		SpringApplication.run(TaxApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Employee employee = new Employee("Rafael",35,15000);
		Employee brazilianEmployee = new Employee("Zara",39,10000);

		System.out.printf("Employee name: %s, age: %d, net salary: U$ %.2f%n", employee.getName(), employee.getAge(), salaryService.netSalary(employee));
		System.out.printf("Employee name: %s, age: %d, net salary: U$ %.2f%n", brazilianEmployee.getName(), brazilianEmployee.getAge(), brazilianSalaryService.netSalary(brazilianEmployee));
	}
}
