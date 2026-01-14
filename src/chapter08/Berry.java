package chapter08;
//상속 키워드 extends
public class Berry extends Fruit{
	
	private String name; //과일 이름
	private String size; //크기
	
//	public Berry() {
//		Fruit f = new Fruit();
//	}
	
	
	//초기화 메소드
	public void set2(String a, String b) {
		name=a; size=b;
	}
	
	public void Disp2() {
		System.out.println("과일이름: "+ name);
		System.out.println("과일크기: "+ size);
	}
}
