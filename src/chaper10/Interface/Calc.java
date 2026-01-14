package chaper10.Interface;

public interface Calc {
	public static final double PI = 3.14;
	int ERROR= -9999999;
	
	int add (int num1, int num2);
	int add2 (int num1, int num2);
	int add3 (int num1, int num2);
	int add4 (int num1, int num2);
	
//	public void display() {} 일반 메소드 사용 불가능
	default void description() {
		System.out.println("정수 계산기");
		}
	//자바 8 부터 제공
	static int totak(int[]arr) {
		int total=0;
		
		for(int i:arr) {
			total += i;
		}
		myStaticmyMethod();
		return total;
	}
	// 자바 9 부터 되는 기능 ->private 메소드는 현재의 클래스에서 만 사용 가능
	private void myMethod() {
		System.out.println("private 메서드");
	}
	
	//정적 메소드 -> 객체 생성과 상관 없이 클래스명으로 사용가능
	private static void myStaticmyMethod() {
		System.out.println("private static 메서드");
	}
	}
