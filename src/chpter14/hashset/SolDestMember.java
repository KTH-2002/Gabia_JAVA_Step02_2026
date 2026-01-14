package chpter14.hashset;

public class SolDestMember {
private int memberId;
private String memberName;


public  SolDestMember() {
	
}


public SolDestMember(int memberId, String memberName) {
	
	this.memberId = memberId;
	this.memberName = memberName;
}


public int getMemberId() {
	return memberId;
}


public void setMemberId(int memberId) {
	this.memberId = memberId;
}


public String getMemberName() {
	return memberName;
}


public void setMemberName(String memberName) {
	this.memberName = memberName;
}

@Override
public int hashCode() {
	return memberId;
}
@Override
public boolean equals(Object obj) {
	if(obj instanceof SolDestMember) {
		SolDestMember member =(SolDestMember)obj;
		
		return this.memberId==member.memberId || this.memberName.equals(member);
	}
	return false;
}

@Override
public String toString() {
	return "SolDestMember [memberId=" + memberId + ", memberName=" + memberName + "]";
}






}
