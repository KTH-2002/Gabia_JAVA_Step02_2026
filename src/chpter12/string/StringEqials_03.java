package chpter12.string;

public class StringEqials_03 {

	public static void main(String[] args) {
		String strVar1 = new String("홍길동"); //heap 메모리가 같은지 반환
		String strVar2 = "홍길동";	//상수풀 (JVM에서 특별 관리하는 메모리 영역 -> Constant pool)
		
		if(strVar1==strVar2) {
			System.out.println("같은 String 객체를 참조");
		}else {
			System.out.println("다른 String 객체를 참조");
		}
		
		//내부 메모리 주소 비교
		if(strVar1.equals(strVar2)) {
			System.out.println("같은 String 객체를 참조");
		}else {
			System.out.println("다른 String 객체를 참조");
		}
		String st1 = new String ("Test");
		String st2 = new String ("tset");
		
		System.out.println(st1==st2);//heap
		
		System.out.println(st1.equals(st2));//data
		
		String str="abc"; //상수풀
		String st3="abc";
		
		System.out.println(str==st3);//heap
		
		Integer i1 = new Integer(100);
		Integer i2 = new Integer(100);
		System.out.println(i1==i2);//heap
		System.out.println(i1.equals(i2));//heap
			 
	}

}
