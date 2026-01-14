package chapter15.hashmap;


//get,set 생략
public record Member(int memberId, String memberName) {

	@Override
	public String toString() {
		return "Member [memberId=" + memberId + ", memberName=" + memberName + "]";
	}
}
