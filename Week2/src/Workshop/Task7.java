package Workshop;

abstract class Shape {
	abstract double Area();
}

class Circle extends Shape {
	double radius;
	
	Circle(double radius){
		this.radius = radius;
	}
	@Override
	double Area() {
		return Math.PI * radius * radius;
	}
}

class Rectangle extends Shape {
	double length;
	double width;
	
	Rectangle(double length, double width){
		this.length = length;
		this.width = width;
	}
	@Override 
	double Area() {
		return length * width;
	}
}
public class Task7 {
	public static void main(String[] args) {
		Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);

        System.out.println("Area of Circle: " + c.Area());
        System.out.println("Area of Rectangle: " + r.Area());
    }

}
