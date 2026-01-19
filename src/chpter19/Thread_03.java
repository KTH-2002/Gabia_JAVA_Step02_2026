package chpter19;

class Mythread extends Thread{

	@Override
	public void run() {
		for(int i=0; i<5; i++) {
			System.out.println("Thread"+Thread.currentThread().getName()+i);
		}
	        try {
	            Thread.sleep(500);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	}
	


public class Thread_03 {
public static void main(String[] args) {
	Mythread thread1 = new Mythread();
	Mythread thread2 = new Mythread();
	
	thread1.start(); // ("Thread"+Thread.currentThread().getName()+i); thread -0

	thread2.start(); // ("Thread"+Thread.currentThread().getName()  ->thread -1
}
}
