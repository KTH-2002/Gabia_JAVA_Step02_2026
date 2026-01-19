package chpter19;

import org.w3c.dom.css.Counter;

class Couter{
	private int count =0;
	
	//공유 자원 한번의 하나의 스레드 만 접근하게함
	synchronized void increment() {
		count++;
	}
	public int getCount() {
		return count;
	}
}

public class Thread_04 {
public static void main(String[] args) {
	
	Couter couter = new Couter();
	
	Runnable task=()->{
		for(int i=0; i<1000; i++) {
			couter.increment();
		}
	};
	Thread thread1 = new Thread(task);
	Thread thread2 = new Thread(task);
	
	thread1.start();
	thread2.start();
	
	try {
		thread1.join();
		thread2.join();
	} catch (Exception e) {
	e.printStackTrace();	
	}
	
	System.out.println(couter.getCount());
	
	
	
}
}
