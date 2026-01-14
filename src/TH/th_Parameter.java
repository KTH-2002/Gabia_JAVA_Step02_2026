package TH;

public class th_Parameter {
	
	public static void Th (int a) {
		int result = a*a;
		System.out.println(a+"의 2승은"+result);
	}
	public static void Th2 (int a, int b) { // 보통은 변수의 역할을 정해서 변수명을 정기 때문에 혼동의 이유가 없다
		int result =1;
		for (int i=0; i<b;i++ ) {	//a,b 둘 중 무엇을 밑,지수로 할지 정하지 않아서 혼동함		 
			result *=a;
		}
		
		System.out.println(a+"의 "+b+"승은"+result);
	}

	public static void main(String[] args) {
		Th(5000);
		Th2(4, 10);
	}

}
