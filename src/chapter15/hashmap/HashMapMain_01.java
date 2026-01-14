package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapMain_01 {

	public static void main(String[] args) {
	Map<String, Integer> map = new HashMap <String,Integer>();
	map.put("김우진", 85);
	map.put("김우", 90);
	map.put("진", 89);
	map.put("김", 10);
	System.out.println("총 Entry 수: " + map.size());
	
	//객체 찾기
	System.out.println("\n이수정: "+map.get("김"));
	System.out.println();
	
	
	//객체 키 모두 받기
	Set<String>Keyset=map.keySet();
	
	//lterator 라는 반복구조로 형변환
	
	Iterator<String> keyInterator=Keyset.iterator();
	
	while(keyInterator.hasNext()) {
		String key=keyInterator.next();
		Integer value = map.get(key);
		System.out.println(key+":"+value);
	}//while
	
	//삭제
	map.clear();
	System.out.println("총 Entry 수: " + map.size());
	}
	

}
