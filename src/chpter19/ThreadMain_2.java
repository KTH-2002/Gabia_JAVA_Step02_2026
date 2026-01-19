package chpter19;

public class ThreadMain_2 {

	public static void main(String[] args) {
		 Thread_02 t = new Thread_02 ();
		 t.start(); //run()
		 //t.run(); //독립적인 공간은 있지만 스레드 역할은 할 수 없다
		 try {
			Thread.sleep(11000);
			System.out.println("종종료료");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
