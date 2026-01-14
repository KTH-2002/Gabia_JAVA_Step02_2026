package chapter08;

public class Washer extends TV{

	public Washer(String brand) {
		super(brand);
		
		
	}
	void turnOn() {
		// TODO Auto-generated method stub
		super.turnOn();
		System.out.println("세탁기를 켭니다.");
	}
}
