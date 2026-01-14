package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;

public class MemberHashMap {

	private final Map<Integer, String> hashMap;

	// 생성자 (HashMap 참조 메모리 확보)
	public MemberHashMap() {
		this.hashMap = new HashMap<>();
	}

	// addMember
	public void addMember1(Member member) {
		hashMap.put(member.memberId(), member.memberName()); // key: memberId, value: Member
	}

	// removeMember: hashMap.containsKey(memberId)
	public boolean removeMember1(int memberId) {
		if (hashMap.containsKey(memberId)) { // 키 존재 확인
			hashMap.remove(memberId); // 삭제
			return true;
		}
		System.out.println(memberId + "가 존재하지 않습니다.");
		return false;
	}

	// addMember
	public void addMember(Member member) {
		hashMap.put(member.memberId(), member.memberName()); // key: memberId, value: Member
	}

	// removeMember: hashMap.containsKey(memberId)
	public boolean removeMember(int memberId) {
		if (hashMap.containsKey(memberId)) { // 키 존재 확인
			hashMap.remove(memberId); // 삭제
			return true;
		}
		System.out.println(memberId + "가 존재하지 않습니다.");
		return false;
	}

	public void showAllMembe1() {
		// Map 순회 정석 중 하나: values()로 value만 출력 (간결)
		for (int ad : hashMap.keySet()) {
			System.out.println(ad + hashMap.get(ad));
		}
	}
}
