package Scenario;

interface Camera{
	void takePhoto();
}
interface MusicPlayer{
	void playMusic();
}
class Smartphone implements Camera,MusicPlayer{
	public void takePhoto() {
		System.out.println("Smartphone takes Photo");
	}
	public void playMusic() {
		System.out.println("Smartphone plays Music");
	}
}
public class MultipleInheritance {

	public static void main(String[] args) {
		Camera cm = new Smartphone();
		MusicPlayer mp = new Smartphone();
		cm.takePhoto();
		mp.playMusic();
		
	}
	
}
