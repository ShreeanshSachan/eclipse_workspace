package java101;

abstract class Figure{
	double dim1;
	double dim2;
	
	Figure(double dim1 , double dim2){
		this.dim1 = dim1;
		this.dim2 = dim2;
	}
	
	abstract double area();
}

class Rectangle extends Figure{
	
	Rectangle(double a , double b){
		super(a,b);
	}
	
	double area() {
		System.out.println("Area of the rectangle");
		return dim1*dim2;
	}
	
}

class Triangle extends Figure{
	
	Triangle(double a , double b){
		super(a,b);
	}
	
	double area() {
		System.out.println("Area of the Triangle");
		return dim1*dim2/2;
	}
	
}

public class abstractClass {

	public static void main(String[] args) {
		
		Rectangle rect = new Rectangle(5,10);
		Figure fig;
		fig = rect;
		System.out.println(fig.area());
		Triangle tri = new Triangle(6,12);
		fig = tri;
		System.out.println(fig.area());
		
	}
}
