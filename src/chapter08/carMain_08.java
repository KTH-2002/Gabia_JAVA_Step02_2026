package chapter08;

public class carMain_08 extends Car {

	@Override
	public void speedUp() {
		speed+=10;
		System.out.println("speed"+speed);
	}

	public static void main(String[] args) {
		carMain_08 ac = new carMain_08();
		ac.speedUp();
		ac.stop();//부모 클래스 메소드
	}

}
