package chpter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {

	public static void main(String[] args) {
		Queue<Message> messageQueue= new LinkedList<Message>();
		
		
		Message lee=new Message("sendMail","이호준");
		messageQueue.offer(lee);
		messageQueue.offer(new Message("sendSNS","이호준"));
		messageQueue.offer(new Message("sendkoot","이호준"));
	
//		Message le e3=new Message("sendMail","이호준");
		
		while(!messageQueue.isEmpty());
		Message message=messageQueue.poll(); //출력 Queue -> 선입선출
		
		switch (message.command) {
		case "sendMail": {
			System.out.println(message.to+"메일메일");
			break;
		}
		case "sendSNS": {
			System.out.println(message.to+"asasd ");
			break;
		}
		case "sendkoot": {
			System.out.println(message.to+"톡톡 ");
			break;
		}
	}

	}
}
