package chapter08;

public class Appliance {
String brand;

//오버라이딩 생성자


public Appliance(String brand) {
	// TODO Auto-generated constructor stub
}

void turnOn() {
	System.out.println(brand + " 전원을 켭니다.");
}

void turnOff() {
	System.out.println(brand + " 전원을 끕니다.");
}
}
