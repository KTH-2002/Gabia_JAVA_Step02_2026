package chper11;

import javax.swing.JOptionPane;

class out{
	static int a=1;
	
	
	
	public class in{
		
		
		public String Infun() {
			return a +"번째 Non-Static 내부";
		}
	}
}



public class NonStatic_01 {
public static void main(String[] args) {
	//1 아웃 클래스 
	out obj1 = new out ();
	//2 in 도 객체를 만들어야 뽑을 수 있음
//	obj1.new in(); 
	out.in obj2=obj1.new in();
	String str=obj2.Infun();
	
	JOptionPane.showMessageDialog(null, str + "\n Success");
}
}
