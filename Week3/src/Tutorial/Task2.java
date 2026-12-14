package Tutorial;


class AreaCalculator {
    void calculateArea(double length, double width) {
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }

    void calculateArea(double side) {
        double area = side * side;
        System.out.println("Area of Square: " + area);
    }

    void calculateArea(float base, float height) {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }

}

public class Task2 {
	 public static void main(String[] args) {
	        AreaCalculator obj = new AreaCalculator();

	        obj.calculateArea(10.0, 5.0);       
	        obj.calculateArea(4.0);            
	        obj.calculateArea(6.0f, 8.0f);     
	    }
}
