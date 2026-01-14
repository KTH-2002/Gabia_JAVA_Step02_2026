package chpter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class SolDeskMemberManger {
	//Hashset 공간을 이용해서 멤버정보 관리
	
	private Set<SolDestMember> members;

// 생성자를 통해서 객체의 메모리 확보
	public SolDeskMemberManger() {
		
	members= new HashSet<SolDestMember>();
	}
	
	public void addMember(SolDestMember member) {
		if(members.add(member)) {
			System.out.println(member.getMemberId()+"님의 회원가입 완료");
		}else {
			System.out.println(member.getMemberId()+"는 이미 존재하는 아이디 입니다.");
		}
	}//add
	
	//출력
	public void showAIIMember() {
		for(SolDestMember member:members) {
			System.out.println(member);
		}
	}
}
