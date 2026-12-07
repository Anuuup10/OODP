package Workshop;


interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Animals {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends Animals implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}
public class Task4 {
	public static void main(String[] args) {
        Eagle e = new Eagle();

        e.eat();
        e.fly();
    }
}
