package chpter14.hashset;

public class SolDeskMemberMain {

	public static void main(String[] args) {
		//SolDeskMember의 객체(멤버) 가 저장 될 수 있는 Hashset이 생성 
		
	SolDeskMemberManger manager = new SolDeskMemberManger();
	
	//회원가입할때 필요한 정보를 저장
	SolDestMember member1=new SolDestMember( 213, "asdas");
	SolDestMember member2=new SolDestMember();
	SolDestMember member3=new SolDestMember();
	SolDestMember member4=new SolDestMember();
	
	manager.addMember(member1);
	manager.addMember(member2);
	manager.addMember(member3);
	manager.addMember(member4);
	
	manager.showAIIMember();
	
	manager.addMember(new SolDestMember(1003,"asdasd"));
	
	System.out.println("=================");
	
	manager.addMember(new SolDestMember(1123132,"asdasd"));
	
	}

}
