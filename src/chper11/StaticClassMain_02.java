package chper11;

import javax.swing.JOptionPane;

class out2{
	
	static int a=1; //정적변수로 모든 객체가 공유
	int b;
	
	
	public static class in{
		
		 String Infun() {
			return a +"번째 Non-Static 내부";
		}
	}
}

public class StaticClassMain_02 {

	public static void main(String[] args) {
		//static 클래스는 직접 접근이 가능

		out2.in obj1=new out2.in();
		//내부 클래스 메소드
		String str= obj1.Infun();
		JOptionPane.showMessageDialog(null, str + "\n Success");
	}

}
