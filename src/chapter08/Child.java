package chapter08;

public class Child extends Parent{ //new Parent()
// 보이지 않지만 상속 받은 후 현재 상황
//	public void method1() {
//		System.out.println("Parent-method1()");
//	}
//	public void method2() {
//		System.out.println("Parent-method2()");
//	}
	
	@Override
	public void method2() {
		System.out.println("Child-method2()");
		
	} 
	public void method3() {
		System.out.println("Child-method3()");
		
	} 

}
