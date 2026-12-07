package Workshop;

class Person {
	void displayInfo() {
		System.out.println("Khanalens");
	}
}

class Employee extends Person {
	void displayRole() {
		System.out.println("I am a CTO");
	}
}

class Manager extends Employee {
	void displayDepartment() {
		System.out.println("Hi I am a Manager");
	}
}

public class Task2 {
	public static void main(String[] args) {
		Manager m = new Manager();
		m.displayDepartment();
		m.displayRole();
		m.displayInfo();
	}
}
