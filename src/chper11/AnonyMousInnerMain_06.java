package chper11;
 
class OutterRunnable{
	Runnable runner=new Runnable() {
		
		@Override
		public void run() {
			System.out.println("Runnble이 구현 된 익명의 클래스 변수");
			
		}
	};
}

public class AnonyMousInnerMain_06 {

	public static void main(String[] args) {
	OutterRunnable out= new OutterRunnable();
	out.runner.run();
		
	}

}
