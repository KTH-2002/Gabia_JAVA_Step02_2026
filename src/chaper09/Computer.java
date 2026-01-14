package chaper09;

//단 하나라도 추상 메소드가 존재하면 추상 클래스이다(키워드:abstract)
public abstract class Computer {
 //추상 메소드 -> body 가 없다
	public abstract void dispiay() ; //하위 클래스 구현부에서 구현하여 사용
	
	public abstract void tyspiay() ; //하위 클래스 구현부에서 구현하여 사용
	
	public void turnOn() {
		System.out.println("전원을 켭니다");
	}
	public void turnOff() {
		System.out.println("전원을 끕니다");
	}
}
