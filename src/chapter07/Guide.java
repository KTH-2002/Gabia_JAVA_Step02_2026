package chapter07;

import java.util.Scanner;

public class Guide {
	
	//멤버변수
	static String point;
	Guset[] guset; //
	Scanner scan;
	
	public static void setPoint(String point) {
	    Guide.point = point;
	}

	public Guide() {
		
	}
	public Guide(int n) {
		point= "발리";
		//관광객수 만큼 메모리 참조공간 확보
		guset = new Guset[n];
		//초기화
		
		for(int i=0; i<n;i++) {
			guset[i]= new Guset();
		}//for
	}//guide
	public static String getPoint() {
		return point;
		
		
	}
}