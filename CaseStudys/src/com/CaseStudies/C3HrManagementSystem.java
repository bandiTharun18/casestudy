package com.CaseStudies;

class Address {

	String city;
	String state;
	int pincode;

	Address(String city, String state, int pincode) {

		this.city = city;
		this.state = state;
		this.pincode = pincode;

	}
}

class Employee {

	int id;
	String name;
	Address address;

	Employee(int id, String name, Address address) {

		this.id = id;
		this.name = name;
		this.address = address;
	}

	Employee(Employee em) {

		this.id = em.id;
		this.name = em.name;
		this.address = em.address;
	}

	Employee(Employee em, boolean deepCopy) {

		this.id = em.id;
		this.name = em.name;
		this.address = new Address(em.address.city, em.address.state, em.address.pincode);
	}

	void display() {

		System.out.println("Id :" + id);
		System.out.println("Name :" + name);
		System.out.println("City :" + address.city);
		System.out.println("State :" + address.state);
		System.out.println("Pincode :" + address.pincode);
		System.out.println("                          ");

	}
}

public class C3HrManagementSystem {

	public static void main(String[] args) {

		Address add = new Address("Hyd", "TG", 500085);

		Employee emp1 = new Employee(100, "Tharun", add);

		emp1.display();

		Employee emp2 = new Employee(emp1);

		emp2.display();

		Employee emp3 = new Employee(emp1, true);

		emp3.id = 101;
		emp3.name = "vinay";
		emp3.address.city = "Banglore";
		emp3.address.state = "KA";
		emp3.address.pincode = 524501;

		emp3.display();
		
		Employee emp4 = new Employee(emp1, true);

		emp4.id = 102;
		emp4.name = "Venkat";
		emp4.address.city = "Nandyala";
		emp4.address.state = "AP";
		emp4.address.pincode = 523001;

		emp4.display();

	}

}
