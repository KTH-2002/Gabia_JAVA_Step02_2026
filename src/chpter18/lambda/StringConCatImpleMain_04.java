package chpter18.lambda;

public class StringConCatImpleMain_04 {

	public static void main(String[] args) {
		String s1 = "Hello";
		String s2 = "World";

		//인스턴스 변수 => 객체
		System.out.println("---인스턴스 변수 => 객체--");
		StringConCatImple concat1 = new StringConCatImple();
		concat1.makeString(s1, s2);
		
		
		System.out.println("==========w============");
		
		//람각식
		StringConcat StringConcat2  =(a,b) -> System.out.println(a+b);
		StringConcat2.makeString("gg", "fff");
		
		StringConcat StringConcat3 = new StringConcat() {
			public void makeString(String s1, String s2) {
				System.out.println(s1+s2);
			
		}

		
	};
		StringConcat3.makeString(s1, s2);
	}
}

