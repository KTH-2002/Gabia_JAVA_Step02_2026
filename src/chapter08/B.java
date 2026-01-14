package chapter08;

public class B {
public void method() {
	A a= new A() ;
	a.field="value";
}
public static void main(String[] args) {
	B b= new B(); //객체
	b.method();
}
}
