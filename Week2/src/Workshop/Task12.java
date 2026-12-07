package Workshop;

interface A {
	void show();
}

interface B {
	void show();
}

class C implements A, B {
	@Override
	public void show() {
		System.out.println("Thank You!");
	}
}
public class Task12 {
	public static void main(String[] args) {
		C c = new C();
		c.show();
	}

}
