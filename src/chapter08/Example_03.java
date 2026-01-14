package chapter08;

import java.util.Scanner;

public class Example_03 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("기본 공격력 입력: ");
		int power =sc.nextInt();
		
		//메소드 활용
		System.out.println("전사의 스킬: "+useSkill(new Warriod(),power));
		System.out.println("마법사의 스킬: "+useSkill(new Mage(),power));
	}

	
	//메소드 목적 -> 다형성 핵심
	
	public static int useSkill(Character_EX02 c, int dmg) {
		return c.attack(dmg);
	}//useSKill
}
