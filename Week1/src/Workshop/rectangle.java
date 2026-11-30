package Workshop;

public class rectangle {
	double width;
	double height;
	
	public rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}
	
	@Override
	public String toString() {
		return "Dimension of rectangle is " + width + " and " +  height;
	}
	public static void main(String[] args) {
		rectangle rectangle = new rectangle(5, 10);
		System.out.println(rectangle);
	}

}
