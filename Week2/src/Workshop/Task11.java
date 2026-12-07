package Workshop;

interface Readable {
	void read();
}

interface Writeable {
	void write();
}

class Book implements Readable, Writeable {
	@Override
	public void read() {
		System.out.println("I can read");
	}
	
	@Override 
	public void write() {
		System.out.println("I can write");
	}
}
public class Task11 {
	public static void main(String[] args) {
		Book b = new Book();
		b.read();
		b.write();
	}

}
