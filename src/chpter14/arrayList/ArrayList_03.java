package chpter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_03 {

	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<String>();
	
		list.add("지건우");
		list.add("김태완");
		list.add("이연승");
		list.add("김자월");
		list.add("김청우");
		list.add("김민석");
		
		System.out.println("아이들팀 전체: "+list);
		System.out.println("---------------------------------------");
	
//		System.out.println("아이들팀 전체:"+list.size());
//		
//		for(int i=0; i<list.size();i++) {
//			System.out.println(list.get(i));
//			
//			System.out.println("-------Iterator-------");
			//list.iterator(): 일반데이터를 반복구조로 형변환 ->hasNext()사용
	Iterator<String>	it= list.iterator();
	
	
	while(it.hasNext()) {
		String v=it.next();
		System.out.println();
	}
	}
	}

