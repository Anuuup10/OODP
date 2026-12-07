package Workshop;

interface Swimable {
	void swim();
}

interface Flyables{
	void fly();
}

class Duck implements Swimable, Flyables {
	@Override
	public void swim() {
		System.out.println("Duck can swim.");
	}
	
	@Override
	public void fly() {
		System.out.println("Duck can fly.");
	}
}
public class Task10 {
	public static void main(String[] args) {
		Duck d = new Duck();
		d.swim();
		d.fly();
	}
}
