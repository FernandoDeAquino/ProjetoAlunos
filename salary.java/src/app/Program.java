package app;

import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import services.BrazilTaxService;
import services.PensionService;
import services.SalaryService;
import services.TaxService;
/*
import services.PensionService;
import services.TaxService;
/*/

public class Program {
	
	public static void main(String[] args) {
		Locale.setDefault(Locale.US); 
		Scanner sc = new Scanner(System.in);
		/*
		TaxService txtService = new TaxService();
		PensionService pensionService = new PensionService();
		
		System.out.println(txtService.tax( 4000.00));
		
		System.out.println(pensionService.discount( 4000.00));
		/*/
		

		System.out.print("Nome: ");
		String name = sc.nextLine();
		System.out.print("Salario: ");
		double grossSalary = sc.nextDouble();
		
		/*TaxService taxService = new TaxService();*/
		
		TaxService taxService = new BrazilTaxService();
		PensionService pensonService = new PensionService();
		
		Employee employee = new Employee(name, grossSalary);
		SalaryService salaryService = new SalaryService(taxService, pensonService);
		
		
				
		double netSalary = salaryService.netSalary(employee);
		System.out.printf("Salario liquido = %.2f%n", netSalary);

		
		sc.close();
	}

}