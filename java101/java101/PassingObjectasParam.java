package java101;

class Boxx{
	int len , wid , hei;
	Boxx(Boxx obj){
		len = obj.len;
		wid = obj.wid;
		hei = obj.hei;
	}
	Boxx(int le , int wi , int he){
		len = le;
		wid = wi;
		hei = he;
	}
	Boxx(){
		len = -1;
		wid = -1;
		hei = -1;
	}
	Boxx(int x){
		len = wid = hei = x;
	}
	void volume() {
		int vol = len*wid*hei;
		System.out.println("The Volume is : "+vol);
	}
}
public class PassingObjectasParam {
	public static void main(String[] args) {
		Boxx o1 = new Boxx();
		Boxx o2 = new Boxx(2);
		Boxx o3 = new Boxx(3,4,5);
		Boxx o4 = new Boxx(o3);
		o1.volume();
		o2.volume();
		o3.volume();
		o4.volume();
	}
}
