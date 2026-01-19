package chpter19;

public class ThreadMultiMain_06 {

	public static void main(String[] args) {
		ThreadMulti_05 t1 = new ThreadMulti_05();
		ThreadMultiMain_06 t2 = new ThreadMultiMain_06();
		
		t1.start();
		t2.start();
	}

}
