package Tutorial;

class Animal {
	String name;
	int weight;
	String color;
	int age;
}

class Dog extends Animal {
	String breed;
	boolean isIndoor;
	
	public Dog(String name, int weight, String color, int age, String breed, boolean isIndoor) {
		this.name = name;
		this.weight = weight;
		this.color = color;
		this.age = age;
		this.breed = breed;
		this.isIndoor = isIndoor;
	}
	
	void displayDog() {
		System.out.println(name + " is a dog. His weight is " + weight + ", color is " + color + ", age is " + age + ", breed is " + breed + " and lives indoor is " + isIndoor);
	}
}

class Cat extends Animal {
	int height;
	
	public Cat(String name, int weight, String color, int age, int height) {
		this.name = name;
		this.weight = weight;
		this.color = color;
		this.age = age;
		this.height = height;
	}
	
	void displayCat() {
		System.out.println(name + " is a cat. His weight is " + weight + ", color is " + color + ", age is " + age + ", and his height is " + height);
	}
}

public class Task5 {
	public static void main(String[] args) {
		Dog d = new Dog("Raja", 60, "white", 20, "Bhusiya", false);
		Cat c = new Cat("Saurabh", 60, "red", 20, 5);
		
		d.displayDog();
		c.displayCat();
	}

}
