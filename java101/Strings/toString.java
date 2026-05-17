package Strings;

class Box{
	int len , wid , hei;
	
	Box(int l , int w , int h){
		len = l;
		wid = w;
		hei = h;
	}
	//defines how an object is represented as text
	//not executed at object creation but only when the object needs to be converted to a string
	public String toString() {
		return "Dimensions are "+len+" by "+wid + " by "+hei;
	}
}

class Shape{
	int len, wid;
	
	Shape(int l , int w){
		len = l;
		wid = w;
	}
	
}
public class toString {
	public static void main(String[] args) {
		
		Box box = new Box(10,12,14);
		String str = "Box : "+box;
		System.out.println(box);
		System.out.println(str);
		
		
		//here it returns <ClassName>@<hashcode>
		//since java runs on JVM, memory address is abstracted and a hashcode is generated for every object
		//hashcodes arent unique and collide
		//java code can not access or rely on raw address
		Shape s = new Shape(10,20);
		String x = "Shape : "+s;
		System.out.println(s);
		System.out.println(x);
	}
}
