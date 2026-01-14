package chapter08;

public class TV extends Appliance{

	

	public TV(String brand2) {
		super(brand2);
		
	}

	void turnOn() {
		// TODO Auto-generated method stub
		super.turnOff();
		System.out.println("TV 화면을 켭니다.");
	}

	

	
}
