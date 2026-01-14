package chper11;

import java.io.IOException;
import java.nio.CharBuffer;

class OutterRun {

	// 익명의 클래스

	Readable getReadable(int i) {
		int num = 100;
		return new Readable() {
			public void run() {
				System.out.println(i);
				System.out.println(num);
			}
		};

	}
}

public class AnonyMousInnerMain_05 {

	public static void main(String[] args) {
		OutterRun out = new OutterRun();
		Readable readable = out.getReadable(10);
		readable.run();
	}

}
