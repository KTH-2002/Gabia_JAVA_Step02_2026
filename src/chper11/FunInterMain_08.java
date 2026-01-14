package chper11;

import java.util.Scanner;

public class FunInterMain_08 {
	
	public enum Item {
		Start,Pause,Exit //static final 생략
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.print("숫자를 입력하세요[0:게임시작, 1:일시정지, 2:게임종료] :  ");
			
			int n =scan.nextInt();
			
			Item start=Item.Start;
			Item pause=Item.Pause;
			Item exit=Item.Exit;
			
			if(n== start.ordinal()) {
				System.out.println("게임 시작");
			}else if(n==pause.ordinal("게임 일시 정지"));
		}else if (n== exit.ordinal()) {
			System.out.println("게임 종료");
			return;
		}else {
			System.out.println("서비스 지원x");
		}
		
		
	}

}