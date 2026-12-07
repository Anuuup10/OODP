package Workshop;

class Vehicle {
	void start() {
		System.out.println("Hello World");
	}
}

class Car extends Vehicle {
	@Override
	void start() {
		System.out.println("Car Started");
	}
}

public class Task1 {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}
}
