package chpter19;

public class DaemonThread_09 implements Runnable{
	static boolean autosava = false;
	
	public static void main(String[] args) {
		 DaemonThread_09 dm = new  DaemonThread_09(); //일반객체
		 Thread t = new Thread(dm); //일반 객체를 스레드로 변환 -> rum()을 start()로 변경
		  t.setDaemon(true); // 데몬스레드로 변환(메인이 종료 되면 자동 종료)
		  t.start();
		  
		  for(int a=0; a<15; a++) {
			  try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			  System.out.println(a);
			  if(a==3) {
				  autosava=true;
			  }
		  }
	}

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(autosava) {
				System.out.println("자동 저장 됩니다");
			}
		}
		
	}

}
