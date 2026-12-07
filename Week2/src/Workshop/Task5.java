package Workshop;

class Animalss {
	Animalss(){
		System.out.println("Animal created");
	}
}

class Dogs extends Animalss {
	Dogs(){
		super();
		System.out.println("Dog created");
	}
}
public class Task5 {
	public static void main(String[] args) {
		Dogs d = new Dogs();
	}
}
