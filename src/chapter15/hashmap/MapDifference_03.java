package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;

public class MapDifference_03 {

	public static void main(String[] args) {
		Map<String, String> hashMap = new HashMap <>();
		
		hashMap.put("apple","red");
		hashMap.put("baba","yellow");
		hashMap.put("grape","purple");
		hashMap.put("ogogo","ogogo");
		
		//순서가 보장 되지 않음
		
		System.out.println("-----------------------------------------------");
		for(Map.Entry<String, String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		
	

	//순서가 보장 되지 않음
	Map<String, String> linkedhashMap = new HashMap <String, String>();
	
	linkedhashMap.put("apple","red");
	linkedhashMap.put("baba","yellow");
	linkedhashMap.put("grape","purple");
	linkedhashMap.put("ogogo","ogogo");
	
	//순서가 보장 되지 않음
	
	System.out.println("-----------------------------------------------");
	for(Map.Entry<String, String> entry2:linkedhashMap.entrySet()) {
		System.out.println(entry.getKey()+": "+entry.getValue());
	
	
}	
	}
}
}