package TH;

import java.util.HashMap;
import java.util.Map;

public class Th_ggg3 {
//	1️⃣ Map<String, Integer> 타입의 Map을 하나 만든다
//
//	이름은 scoreMap
//
//	2️⃣ 문자열 변수 name을 만든다
//
//	값: "수민"
//
//	3️⃣ 정수 변수 score1을 만든다
//
//	값: 60
//
//	4️⃣ 정수 변수 score2를 만든다
//
//	값: 90
//
//	5️⃣ 아래 순서대로 put 한다
//
//	"수민" → 60
//
//	"수민" → 90
//
//	⚠️ 반드시 같은 key(name)를 사용해야 한다
//
//	6️⃣ "수민"의 점수를 get으로 출력한다
//	7️⃣ 현재 Map에 총 몇 명이 들어 있는지 출력한다
	public static void main(String[] args) {
			Map<String, Integer>scoreMap = new HashMap<String, Integer>();
			String name = "수민";
			int score1 =60;
			int score2 =90;
			
			scoreMap.put(name, score1);
			
			System.out.println(scoreMap.get(name));
			scoreMap.put(name, score2);
			System.out.println(scoreMap.get(name));
			System.out.println(scoreMap.size());
			
	}
}
