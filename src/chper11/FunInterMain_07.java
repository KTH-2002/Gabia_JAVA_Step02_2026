package chper11;FunInterMain_07

public class  {
	
	public void test() {
		
		new FunInter() {
			
			@Override
			public void printData() {
			System.out.println("ㅣ");
			}
		}.printData();//객체명 대신 메소드 호출
	}

	public static void main(String[] args) {
		
		FunInterMain_07 fu = new FunInterMain_07();
		fu.test();
	}

}
