package chpter12.warpper;

public class IntegerMain_01 {

	public static void main(String[] args) {
		
		//int: 기본형 | Intger: 참조형
		Integer i = new Integer(100); // int i= 100; 이랑 꼭같음
		
		Integer num=100;
		
		int iNum=num.intValue();
		
		int jNum=200;
			
		//Intger -> int 로 바꿈 언박싱
		int sum=iNum+jNum;
		System.out.println(sum);
		int total=num.intValue()+jNum;
		System.out.println(total);
		
		//int -> Integer 오토박싱
		Integer x =jNum;
		Integer y= Integer.valueOf(jNum);
		System.out.println(x);
		System.out.println(y);

	}

}
