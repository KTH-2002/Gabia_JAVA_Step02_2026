package chaper10.Interface;

public class CalculatorMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 10;
		int num2 =5 ;
		
		Calc calc = new CompleteCalc2();
		
		System.out.println("----default Method----");
		calc.description(); // 재정의된 메서드 호출
		System.out.println();
		
		System.out.println("----static Method----");
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("1~5까지의 합: " + Calc.totak(arr)); // 정적 메서드 호출
		System.out.println();
	
		System.out.println("----interface Method----");
		System.out.println("num1 + num2: " + calc.add(num1, num2));
		System.out.println("num1 - num2: " + calc.add2(num1, num2));
		System.out.println("num1 X num2: " + calc.add3(num1, num2));
		System.out.println("num1 / num2: " + calc.add4(num1, num2));
		System.out.println();
		
		System.out.println("----ssssssssssss----");
		
		CompleteCalc2 calc2 = new CompleteCalc2();
		calc2.showInfo();
	}

}
