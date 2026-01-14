package chpter14.queue;

import java.util.Queue;
import java.util.LinkedList;

public class MyQueue {
	Queue<String> q = new Queues2<String>();
	
	 public void enQueue (String data){
		 q.add(data);
	 }
	
	 public String deQueue(){
		 int len=q.size();
		 
		 if(len==0) {
			 System.out.println("큐가 비어 있습니다");
			 return null;
		 }
		 return(q.remove(0));
	 }

	@Override
	public String toString() {
		return q.toString();
		}
	 
	 
}
