package TH;



public class th_01 {
public static void por(int number, int number2) {
	int lest = 1;
	for(int i = 0; i<number2; i++) {
		lest *= number;
	}
	System.out.println(number+ ","+ number2);
}
	
	
	
	
	public static void main(String[] args) {
		por(20,10);
	}
}
