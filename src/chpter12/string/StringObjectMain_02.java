package chpter12.string;

public class StringObjectMain_02 {

	public static void main(String[] args) {
		StringObject stob = new StringObject();
		stob.setVaObject(stob);
		System.out.println(stob.getVaObject());
		
		StringObject stob2 = new StringObject();
		
//		//오토박싱
//		Integer v2= new Integer(100);
		
		stob2.setVaObject(100);
		System.out.println(stob2.getVaObject());
		
		
		int i = (int)  stob2.getVaObject();
		System.out.println(i+2);
	}

}
