package chpter14.vector;

import java.util.Collection;
import java.util.Vector;

public class VectorCapacity_01 {
	//Vector 방식: 동기화 즉 멀티스레드에서 사용
	//최근에는 ARRayList를 기본으로 사용하고 synchrinizedList 를 추가하여 사용
	
	public static void main(String[] args) {
//		List <String>sysList =Collection.syncgronizezedList(new ArrayList<>());
		
		//구버젼 (기본용량 10)
		Vector<String> vector = new Vector<String>();
		
		
		System.out.println("---------------기본-------------------");
		System.out.println("초기 크기: "+ vector.size());
		System.out.println("초기 용량:"+vector.capacity());
		
		vector.add("apple");
		vector.add("Banana");
		vector.add("Cherry");
		
		System.out.println("----------3개 증가 후------------------------");
		System.out.println("초기 크기: "+ vector.size());
		System.out.println("초기 용량:"+vector.capacity());
		
		for(int i = 0; i<8; i++) {
			vector.add("Fruit"+(i+1));
		}
		
		// 용량 초과 시 기존 크기 2배 증가
				System.out.println("------------데이터 11개 증가 후 크기------------");
				System.out.println("초기 크기: " + vector.size());
				System.out.println("초기 용량: " + vector.capacity());
	}

}
