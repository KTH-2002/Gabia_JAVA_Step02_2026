package TH;

import java.util.HashMap;
import java.util.Map;

public class Th_ggg2 {
//	1️⃣ 문자열 변수를 하나 만든다
//
//	변수 이름: name
//
//	값: "준호"
//
//	2️⃣ 정수형 변수를 하나 만든다
//
//	변수 이름: score
//
//	값: 75
//
//	3️⃣ Map<String, Integer> 타입의 Map을 하나 만든다
//
//	이름은 scoreMap
//
//	4️⃣ 위에서 만든 변수를 사용해서 put 한다
//
//	"준호" → 75
//
//	⚠️ 문자열을 직접 "준호"라고 쓰지 말고
//	👉 반드시 name 변수를 사용해서 put 할 것
//
//	5️⃣ name 변수를 사용해서 점수를 get하고 출력한다
//	6️⃣ 현재 Map에 총 몇 명이 들어 있는지 출력한다
	public static void main(String[] args) {
		String name ="준호";
		int score = 75;
		
		Map<String, Integer> scoreMap = new HashMap<String, Integer>();
		scoreMap.put(name,score);
		System.out.println(scoreMap.get(name));
		System.out.println(scoreMap.size());
		
		
	}
}
