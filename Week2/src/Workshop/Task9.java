package Workshop;

interface Runnable {
	public void run();
	
}

class Carss implements Runnable {
	@Override 
	public void run() {
		System.out.println("Car is running");
	}
}
public class Task9 {
	public static void main(String[] args) {
		Carss c = new Carss();
		c.run();
	}
}
