package Tutorial;


class Shape {
	String color;
	 
    void printArea() {
        System.out.println("Area of Shape");
    }
}

class Rectangle extends Shape {
	double length;
	double width;
	
	Rectangle(String color, double length, double width) {
        super.color = color;
        this.length = length;
        this.width = width;
    }
	
	@Override
	void printArea() {
        double area = length * width;

        System.out.println("Rectangle Color: " + color);
        System.out.println("Rectangle Area: " + area);
    }
}

class Square extends Shape {
	double length;
	
	Square(String color, double length){
		super.color = color;
		this.length = length;
	}
	
	@Override
	void printArea() {
		double area = length * length;
		
		System.out.println("Square Color: " + color);
		System.out.println("Square Area: " + area);
	}
}
public class Task6 {
	public static void main(String[] args) {
		Rectangle r = new Rectangle("Red", 10, 5);
		Square s = new Square("Blue", 5);
		
		r.printArea();
		s.printArea();
	}

}
