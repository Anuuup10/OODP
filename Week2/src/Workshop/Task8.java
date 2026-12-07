package Workshop;

abstract class Appliance {
	void turnOn() {
		System.out.println("Appliances are turned on");
	}
	
	abstract void operate();
}

class WashingMachine extends Appliance {
	@Override
	void operate() {
		System.out.println("Washing Machine is operating nicely");
	}
}
public class Task8 {
	public static void main(String[] args) {
		WashingMachine w = new WashingMachine();
		w.turnOn();
		w.operate();
	}
}
