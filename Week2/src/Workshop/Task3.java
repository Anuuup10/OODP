package Workshop;

class Animal {
	void sound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	@Override
	void sound() {
		System.out.println("Dog Barks");
	}
}

class Cat extends Animal {
	@Override
	void sound() {
		System.out.println("Cat Meows");
	}
}

public class Task3 {
	public static void main(String[] args) {
		Dog d = new Dog();
		Cat c = new Cat();
		
		d.sound();
		c.sound();
	}

}
