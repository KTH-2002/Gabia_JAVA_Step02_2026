package chapter08;

public class Taxi extends Vehicle {
private int taxinum = 1005;



@Override
public void run() {
	System.out.println(taxinum+"번 택시가 달립니다");
	
}
}
