package chper11;

class Outter { // 익명의 클래스
	int outnum = 100;

static	int sNum = 200;

	Runnable getRunnable(int i) {

		int num = 100;

		class MyRunnable implements Runnable {

			int localnum = 10;

			@Override
			public void run() {

				System.out.println("num=" + num);
				System.out.println("localnum=" + localnum);
				System.out.println("(외부)outnum=" + outnum);
				System.out.println("(외부 Metasoace)sNum=" + Outter.sNum);

			}

		}
		return new MyRunnable();
	}
}

public class LocalInner_04 {

	public static void main(String[] args) {
		Outter out = new Outter ();
		Runnable runner=out.getRunnable(10);
		runner.run();
	}

}
