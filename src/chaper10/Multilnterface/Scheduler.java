package chaper10.Multilnterface;

import chapter08.Fruit;

public interface Scheduler {
	//다음 고객의 콜
	public void getNextCall();
	
	//상담원에게 콜 전달
	public void sendCallToAgent();
	
	
	
}