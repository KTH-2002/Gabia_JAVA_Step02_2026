package chapter08;

import java.nio.channels.Channel;

public class DmbCellPhoneMain_07 {

	public static void main(String[] args) {
		DmbCellPhone cellphone = new DmbCellPhone(11, "자바폰", "블랙");
		//상속받은 필드
		 System.out.println("모델: " + cellphone.model);
	        System.out.println("색상: " + cellphone.color);

	        // 자식 클래스 필드
	        System.out.println("채널: " + cellphone.channel);
	        
	        //전화통화 구현
	        cellphone.powerOn();
	        cellphone.bell();
	        cellphone.sendVoice("?");
	        cellphone.receiveVoice("ㄴ");
	    
	   
	        cellphone.turnOnDmb();
	        cellphone.changeChannelDmb(15);
	        cellphone.turnOffDmb();

	        cellphone.powerOff();
	}

}
