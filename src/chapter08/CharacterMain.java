package chapter08;

import java.util.Scanner;

public class CharacterMain {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		Character_EX02[] cs1 = { new Warriod(), new Mage() };
	
		System.out.println("공격력을 입력하세요: ");
		int a = scan.nextInt();
		 
	for(Character_EX02 c: cs1) {
		System.out.println(c.getClass().getSimpleName()+c.attack(a));
		
	}
		
		
	}
	

}
