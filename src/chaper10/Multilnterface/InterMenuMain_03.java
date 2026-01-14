package chaper10.Multilnterface;

public class InterMenuMain_03 implements inInter_Meni3 {

	public static void main(String[] args) {
		
		InterMenuMain_03 it = new InterMenuMain_03 ();
		
		Inter_Meni1 it1 =it;
		Inter_Meni2 it2 =it;
		inInter_Meni3 it3 =it;
		System.out.println("-----------a");
		System.out.println(it.jajang());
		System.out.println(it.jjambbong());
		it1.show();
		
		System.out.println("---------------2");
		System.out.println(it2.teangsuyuck());
		
		System.out.println("---------------3");
		System.out.println(it3.boggembab());
		
		
	}

	@Override
	public String jajang() {
		// TODO Auto-generated method stub
		return "배고프다";
	}

	@Override
	public String jjambbong() {
		// TODO Auto-generated method stub
		return "ㅁㅁㅁ";
	}

	@Override
	public String teangsuyuck() {
		// TODO Auto-generated method stub
		return "ㄴㄴㄴ";
	}

	@Override
	public String boggembab() {
		// TODO Auto-generated method stub
		return "ㅁㄴㅇㅁㄴ";
	}

}
