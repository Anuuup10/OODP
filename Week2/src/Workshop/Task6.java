package Workshop;

class Vehicles {
	void start() {
		System.out.println("Vehicle Started");
	}
}


class Cars extends Vehicles {
	@Override
	void start() {
		super.start();
		System.out.println("Car Started");
	}
}

public class Task6 {
	public static void main(String[] args) {
		Cars c = new Cars();
		c.start();
	}

}
