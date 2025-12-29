package com.CaseStudies;

import java.util.Scanner;

public class EmpSalAndElig {

	String name;
	int age;
	double basicSalary;
	double bonus;
	double pf;
	double tax;
	int experience;
	boolean isPermanent;

	EmpSalAndElig(String name,int age,double basicSalary, double bonus, double pf, double tax, int experience,boolean isPermanent) {

		this.name=name;
		this.age=age;
		this.basicSalary=basicSalary;
		this.bonus=bonus;
		this.pf=pf;
		this.tax=tax;
		this.experience=experience;
		this.isPermanent=isPermanent;
	}
	
	double calculateGrossSalary() {
		return basicSalary+bonus;
	}
	
	double calculateDeduction() {
		return pf+tax;
	}
	
	double calculatNetSalary() {
		return calculateGrossSalary()-calculateDeduction();
	}
	
	
	
	void display() {
		
		experience++;
		
		bonus +=1000;
		
		
		if(experience>3) {
				System.out.println("Experience is More than 3 years");
			}
			else
			{
				System.out.println("Experience is less than 3 years");
			}
		
		boolean PermanetAndExperience=isPermanent && experience>3;
		boolean PermanetOrExperience=isPermanent || experience>5;

		
		
		String eligibility= calculatNetSalary()>=30000 ? "Eligible":"NotEligible";
		 
		String PermanentStatus= isPermanent ? "permanent":"notPermanent";
		
		System.out.println("                                       ");
		System.out.println("Name of the employee : "+name);
		System.out.println("Age of the employee : "+age);
		System.out.println("Experience : "+experience);
		System.out.println("Bonus : "+bonus);
		System.out.println("Gross salary :"+calculateGrossSalary());
		System.out.println("Net salary :"+calculatNetSalary());
		System.out.println("Eligibility : "+eligibility);
		System.out.println("Permanent status : "+PermanentStatus);
		System.out.println("Permanent status && experience > 3 : "+PermanetAndExperience);
		System.out.println("Permanent status || experience > 5 : "+PermanetOrExperience);


	}
	
	

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Name of Emmployee :");
		String name=sc.nextLine();
		
		System.out.println("Enter the age :");
		int age=sc.nextInt();
		
		System.out.println("Enter the basic salary :");
		double basicSalary=sc.nextDouble();
		
		System.out.println("Enter the bonus :");
		double bonus=sc.nextDouble();
		
		System.out.println("Enter the pf amount :");
		double pf=sc.nextDouble();
		
		System.out.println("Enter the tax amount :");
		double tax=sc.nextDouble();
		
		System.out.println("Enter the experience :");
		int experience=sc.nextInt();
		
		System.out.println("Enter perminanent or not ? :");
		boolean isPermanent=sc.nextBoolean();
		
		EmpSalAndElig emp=new EmpSalAndElig(name,age,basicSalary,bonus,pf,tax,experience,isPermanent);
		
		emp.display();
		
		sc.close();

	}
	

}
