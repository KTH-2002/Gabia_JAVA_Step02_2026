package chpter13;

public class GeneralcMain02 {

	public static void main(String[] args) {
		
		General general = new General();
		
		//정수형 배열 (오토박스)
		Integer[] arr= {10,20,30,40,50};
		general.printArr(arr);
 		
		//실수형
 		Double[] dArr = { 10.1, 20.1, 30.1, 40.1, 50.1 };
		general.printArr(dArr);
		
		//문자형
		Character[] cArr = { 'A', 'B', 'C', 'D', 'E' };
		general.printArr(cArr);
	}

}
