package chapter15.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class HashMapMain_5 {

	public static void main(String[] args) {
		Map<String, Integer> inventory = Collections.synchronizedMap(new HashMap<>());
		
		inventory.put("apple",30);
		inventory.put("baba",20);
		inventory.put("grape",15);
		inventory.put("ogogo",600000);
		
		//순서가 보장 되지 않음
		
		System.out.println("-----------------------------------------------");
		for(Map.Entry<String, Integer> entry:inventory.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		
		}

		Scanner scan = new Scanner(System.in);
		System.out.print("\n재고를 확인할 상품명을 입력하세요: ");
		String product = scan.nextLine();
	
		if(inventory.containsKey(product)) {
			System.out.println(product+"의 재고는: "+inventory.get(product)+"개 입니다");
		}else {
			System.out.println("재고가 없습니다");
		} 
		System.out.println("\n 재고를 업데이트 할 상품명을 입력하세요");
		if (inventory.containsKey(updateProuduct)) {
			System.out.println("추가 할 수량을 입력하세요. : ");
			int addQuantity = scan.nextInt();
			inventory.put(updateProuduct,inventory.get(updateProuduct)+addQuantity );
			System.out.println(updateProuduct+"의 재고는 현재"+inventory.get(updateProuduct));
		}else {
			System.out.println("해당 상품은 재고에 없습니다.");
		
		}

	}
}
