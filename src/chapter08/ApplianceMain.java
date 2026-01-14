package chapter08;

public class ApplianceMain {

	public static void main(String[] args) {
		TV tv = new TV("Samsung");
		Washer  washer = new  Washer("엘쥐");
		tv.turnOn();
		washer.turnOn();
		
		Appliance[]list =new Appliance[3];
		list[0]= new Washer("LG");
		list[1]= new Washer("삼성");
		list[2]= new Washer("LA");
		
		for(Appliance a:list) {
			a.turnOff();
		}
	}

}
