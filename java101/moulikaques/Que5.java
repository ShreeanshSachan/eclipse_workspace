package moulikaques;

abstract class Shape{

	public abstract void draw();
	
}

class Line extends Shape{
	
	@Override
	public void draw() {
		System.out.println("Draw a Line\n");
	}
	
}

class Rectangle extends Shape{
	
	@Override
	public void draw() {
		System.out.println("Draw a Rectangle\n");
	}
	
}

class Cube extends Shape{
	
	@Override
	public void draw() {
		System.out.println("Draw a Cube\n");
	}
}

public class Que5 {

	public static void main(String[] args) {
		
		Shape line = new Line();
		Shape rectangle = new Rectangle();
		Shape cube = new Cube();
		
		line.draw();
		rectangle.draw();
		cube.draw();
		
	}
	
}
