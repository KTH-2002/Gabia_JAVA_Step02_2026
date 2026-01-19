package chpter18.lambda;


public class AddMain_01 {

	public static void main(String[] args) {
		//Lambda:메소드 이름이 없다 -> 매개변수를 활용한 수행문만 존재\
		
		Add addF =(x,y) -> x+y;
		
		System.out.println(addF.add(3, 5));
	}
	
}
