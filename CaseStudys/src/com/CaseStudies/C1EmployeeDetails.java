package com.CaseStudies;

class C1EmployeeDetails {

	int EmpId;
	String EmpName;
	int EmpAge;
	String EmpDepartment;
	double salary;

	C1EmployeeDetails() {
		this.EmpDepartment = "Default";
	}

	C1EmployeeDetails(int EmpId, String EmpName, int EmpAge, String EmpDepartment, double salary) {

		this.EmpId = EmpId;
		this.EmpName = EmpName;
		this.EmpAge = EmpAge;
		this.EmpDepartment = EmpDepartment;
		this.salary = salary;

	}

	C1EmployeeDetails(C1EmployeeDetails em) {

		this.EmpId = em.EmpId;
		this.EmpName = em.EmpName;
		this.EmpAge = em.EmpAge;
		this.EmpDepartment = em.EmpDepartment;
		this.salary = em.salary;

	}

	void show() {
		
		
		System.out.println("--------DETAILS OF EMPLOYEE---------");
		System.out.println("                                ");
		System.out.println("Id of the employee :" + EmpId);
		System.out.println("Name of the employee :" + EmpName);
		System.out.println("Age of the employee :" + EmpAge);
		System.out.println("Department of the employee :" + EmpDepartment);
		System.out.println("salary of the employee :" + salary);
		System.out.println("                                ");

	}

	public static void main(String[] args) {

		C1EmployeeDetails EmpD = new C1EmployeeDetails();
		EmpD.EmpId = 202501;
		EmpD.EmpName = "Tharun";
		EmpD.EmpAge = 23;
		EmpD.salary = 80000;
		EmpD.show();

		C1EmployeeDetails EmpD1 = new C1EmployeeDetails(202502, "Vinay", 25, "Java Developer", 100000);
		EmpD1.show();

		C1EmployeeDetails EmpD2 = new C1EmployeeDetails(EmpD1);
		EmpD2.EmpId=202503;
		EmpD2.EmpName = "Vikram";
		EmpD2.EmpAge = 22;
		EmpD2.EmpDepartment="Data Science";
		EmpD2.salary=150000;
		EmpD2.show();
		
		C1EmployeeDetails EmpD3 = new C1EmployeeDetails(EmpD2);
		EmpD3.EmpId=202504;
		EmpD3.EmpName="Bharath";
		EmpD3.EmpAge=23;
		EmpD3.show();

	}
}
