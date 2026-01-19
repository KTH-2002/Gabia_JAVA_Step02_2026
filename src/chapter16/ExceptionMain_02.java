package chapter16;

public class ExceptionMain_02 {

	public static void main(String[] args) {
		int var =50;
		int date =0;
		
		try {
			System.out.println(var/date);
		}catch (NegativeArraySizeException | ArithmeticException nae) {
			System.out.println("0이 아닌 숫자로만 입력하세요");
			
		}catch (Exception e) {
			System.out.println("예외 발생");
			
		}
		System.out.println("progrm end");
	}

}
