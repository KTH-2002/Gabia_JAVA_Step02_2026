package chapter08;

import java.nio.file.spi.FileSystemProvider;
import java.util.Scanner;

public class Main  {	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
		// 방법1
		Example_01[] calculators = { new CalPlus(), new CalMinus() };
		
		System.out.println("정수 A를 입력하세요: ");
		int a = scan.nextInt();
		System.out.println("정수 b를 입력하세요: ");
		int b = scan.nextInt();
		
	
		
		  for (Example_01 ca : calculators) {
			  System.out.println (ca.getClass().getSimpleName()+": "+ca.getReslt(a, b));
	        }
		  System.out.println();

	    
	
		
//		Example exam = new CalPlus();
//		Example exam2 = new CalMinus();
//		int c= exam.getReslt(20,10);
//		System.out.println(c);
//		
//		int c2= exam2.getReslt(20,10);
//		System.out.println(c2);
	
	// 방법2
		  int ad = calc(new CalPlus(),a,b);
		  System.out.println("두수의 합: "+ad);
		  int ad2 = calc(new CalMinus(),a,b);
		  System.out.println("두수의 차: "+ad2);
		  
		  System.out.println();
		  
		  System.out.println("두 수의 합:"+ calc(new CalPlus(),a,b));
		  System.out.println("두 수의 차:"+ calc(new CalMinus(),a,b));
	}
	
	public static int calc(Example_01 c1, int a, int b) {
		return c1.getReslt(a, b);
	}
	}




