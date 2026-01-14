package TH;

import java.util.HashMap;
import java.util.Map;

public class Th_ggg {
////1️⃣ Map<String, Integer> 타입의 Map을 하나 만든다
//
//이름은 scoreMap
//
//2️⃣ 아래 정보를 put으로 저장한다
//
//"민수" → 80
//
//"지연" → 90
//
//3️⃣ "민수"의 점수를 get으로 꺼내서 출력한다
//
//4️⃣ 현재 Map에 총 몇 명이 들어 있는지 출력한다
	public static void main(String[] args) {
			Map<String, Integer> scoreMap = new HashMap<String, Integer>();
			scoreMap.put("민수", 80);
			scoreMap.put("지연", 90);
			
			System.out.println(scoreMap.get("민수"));
			System.out.println(scoreMap.size());
	}
}
