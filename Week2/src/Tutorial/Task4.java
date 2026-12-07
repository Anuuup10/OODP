package Tutorial;

class GrandParent {
	void displayGrant() {
		System.out.println("I am GrandParent");
	}
}

class Parent extends GrandParent {
	void displayParent() {
		System.out.println("I am Parent");
	}
}

class child extends Parent {
	void displayChild() {
		System.out.println("I am Child");
	}
}
public class Task4 {
	public static void main(String[] args) {
		child c = new child();
		c.displayChild();
		c.displayParent();
		c.displayGrant();
	}

}
