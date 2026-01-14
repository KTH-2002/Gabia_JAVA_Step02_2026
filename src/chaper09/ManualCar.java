package chaper09;

public class ManualCar extends Car {

	@Override
	public void drive() {
	System.err.println("사람이 운전을 합니다");
	System.err.println("사람이 핸들을 조작합니다");
		
	}

	@Override
	public void stop() {
		System.out.println("브레이크 정지");
	}

}
