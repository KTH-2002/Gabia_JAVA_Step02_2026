package chapter15.hashmap;

public class MemberHashMapMain_06 {

	public static void main(String[] args) {
		MemberHashMap memberHashMap = new MemberHashMap();

		memberHashMap.addMember(new Member(1001, "이수정"));
		memberHashMap.addMember(new Member(1002, "박진영"));
		memberHashMap.addMember(new Member(1003, "김우진"));

		Member memberJung = new Member(1004, "정하나");
		memberHashMap.addMember(memberJung);

		memberHashMap.showAllMembe1();

		memberHashMap.removeMember(1002);

		// 중복이 안됨(= 같은 key면 덮어써짐)
		memberHashMap.addMember(new Member(1003, "김우진"));
		memberHashMap.showAllMembe1();
	}
}
