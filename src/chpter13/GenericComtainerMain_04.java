package chpter13;

import java.util.function.IntConsumer;

public class GenericComtainerMain_04 {

	public static void main(String[] args) {
		//문자열 아이템을 저장하는 객체 (StringContainer)
		GenericComtainer<String> stringContainer = new  GenericComtainer<String>(5);
		stringContainer.addItem("apple");
		stringContainer.addItem("Banana");
		stringContainer.addItem("Chqws");
		
		stringContainer.printItems();
		
		//타입제한으로 사용 불가능
//		String[] intArray = { "1", "2", "3", "4", "5" };
//		System.out.println("Sum of int array:"+stringContainer.sum(stringContainer));
		
		
		
		GenericComtainer<Integer> stringContainer1 = new  GenericComtainer<Integer>(5);
		stringContainer1.addItem(10);
		stringContainer1.addItem(20);
		stringContainer1.addItem(30);
		
		stringContainer1.printItems();
		
		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("Sum of int array:"+stringContainer1.sum(intArray));
		
		GenericComtainer<Double> stringContainer2 = new  GenericComtainer<Double>(5);
		stringContainer2.addItem(10.1);
		stringContainer2.addItem(20.2);
		stringContainer2.addItem(30.3);
		
		stringContainer.printItems();
		
		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
		System.out.println("Sum of int array:"+stringContainer2.sum(intArray));
		
	}

}
