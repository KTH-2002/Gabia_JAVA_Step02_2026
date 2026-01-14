package chaper10.Multilnterface;

public class PriorityAllocation implements Scheduler{

	@Override
	public void getNextCall() {
		System.out.println("종료");
		
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("업무 Skill 값이 가장 높은 상담원에게 우선적으로 배분 합니다.");
		
	}

}
