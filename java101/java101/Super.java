package java101;

class Boxxxx{
	double length;
	double width;
	double depth;
	
	Boxxxx(Boxxxx ob){
		length = ob.length;
		width = ob.width;
		depth = ob.depth;
	}
	
	Boxxxx(int len , int wid , int dep){
		this.length = len;
		this.width = wid;
		this.depth = dep;
	}
	
	Boxxxx(double x){
		length = width = depth = x;
	}
	
	Boxxxx(){
		length = width = depth = -1;
	}
	
	double volume() {
		return length*width*depth;
	}
}

class BoxColor extends Boxxxx{
	String Color;
	
	BoxColor(int l , int w , int d , String Col){
		super(l,w,d);
		this.Color = Col;
	}
	
	BoxColor(){
		super();
		this.Color = "\0";
	}
	
	BoxColor(double len , String Col){
		super(len);
		this.Color = Col;
	}
	BoxColor(BoxColor obj){
		super(obj);
		this.Color = obj.Color;
	}
}

public class Super {
	public static void main(String[] args) {
		BoxColor box1 = new BoxColor(10,20,30,"Blue");
		BoxColor box2 = new BoxColor();
		BoxColor box3 = new BoxColor(2,"Purple");
		BoxColor clone = new BoxColor(box1);
		
		double vol1 = box1.volume();
		System.out.println("volume of box1 is "+vol1);
		System.out.println("Color of box1 is "+box1.Color);
		System.out.println();
		
		double vol2 = box2.volume();
		System.out.println("volume of box2 is "+vol2);
		System.out.println("Color of box2 is "+box2.Color);
		System.out.println();
		
		double vol3 = box3.volume();
		System.out.println("volume of box3 is "+vol3);
		System.out.println("Color of box3 is "+box3.Color);
		System.out.println();
		
		double vol4 = clone.volume();
		System.out.println("volume of box2 is "+vol4);
		System.out.println("Color of box2 is "+clone.Color);
		System.out.println();
		
		
		
	}
}
