package chper11;

public class StaticInnter_03 {

	int a = 10;
	private int b = 100;
	static int c = 200;

	static class Inner {
		static int d = 1000;

		public void printData() {
//			System.out.println("Metaspce 영역이 아니므로 사용 불가능"+a);
//			System.out.println("Metaspce 영역이 아니므로 사용 불가능"+b);
			System.out.println("Metaspce 영역이 아니므로 사용 가능" + c);
			System.out.println("Metaspce 영역이 아니므로 사용 가능" + d);
		}
	}

	public static void main(String[] args) {
		
		Inner inner = new Inner();
		inner.printData();
		
	}
}
