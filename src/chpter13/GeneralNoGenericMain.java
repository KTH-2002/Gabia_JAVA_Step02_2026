package chpter13;

public class GeneralNoGenericMain {

	public static void main(String[] args) {
		
		GeneralNoGeneric general = new GeneralNoGeneric();
		
		//정수형 배열 (오토박스)
		Integer[] arr= {10,20,30,40,50};
		general.printIntArr(arr);
 		
 		Double[] dArr = { 10.1, 20.1, 30.1, 40.1, 50.1 };
		general.printIntArr(dArr);

		Character[] cArr = { 'A', 'B', 'C', 'D', 'E' };
		general.printIntArr(cArr);
	}

}
