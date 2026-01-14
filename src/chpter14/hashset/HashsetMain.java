package chpter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class HashsetMain {

	public static void main(String[] args) {
		Set<String> hashset = new HashSet<String>();

		hashset.add("apple");
		hashset.add("banana");
		hashset.add("Orange");

		hashset.add("Orange");
		
		System.out.println("Hashset"+hashset);
		
		if(hashset.contains("Banana")) {
			
			System.out.println("바나나 확인");
		}
		hashset.r("Orange");
	}

}
