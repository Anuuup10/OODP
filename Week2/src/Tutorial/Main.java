package Tutorial;

class Person {
	 String name;
	 int age;
}
 
class Employee extends Person {
	int employeeId;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
    }
}
 
public class Main {
	 public static void main(String[] args) {
	        Employee emp = new Employee();
	        emp.name = "Anup";
	        emp.age = 20;
	        emp.employeeId = 101;
	        emp.display();
	    }
}
