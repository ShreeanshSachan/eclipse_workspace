package java101;

class Box{
	double width;
	double height;
	double length;
	Box(double w, double h, double l){
		width = w;
		height = h;
		length = l;
	}
	double volume() {
		return length*width*height;
	}
	//finalize() is deprecated and it's usage is discouraged
	protected void finalize() {
		System.out.println("Exiting program");
	}
}
public class class_objects{
	
	public static void main(String[] args) {
		Box b1 = new Box(1,2,3);
		Box b2 = new Box(4,5,6);
		System.out.println("The volume of Box-1 is : "+b1.volume());
		System.out.println("The volume of Box-2 is : "+b2.volume());
		
	}
}