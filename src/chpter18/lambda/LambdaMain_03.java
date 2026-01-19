package chpter18.lambda;

@FunctionalInterface
interface MyFunctionInterface {

	void showMsg(String massage);
}

public class LambdaMain_03 {

	public static void main(String[] args) {
	MyFunctionInterface f=	s -> System.out.println(s);
	
	
	//1
	f.showMsg("람각식");
	
	//2
	showMyMsg(f);
	
	}
 public static void showMyMsg(MyFunctionInterface f) {
	 f.showMsg("매개 변수수 사용 람각");
 }
	
}
