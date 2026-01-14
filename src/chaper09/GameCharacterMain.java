package chaper09;

public class GameCharacterMain {

	public static void main(String[] args) {
		
		
		
	System.out.println("-------전사----------");
	
		Warriod game = new Warriod();
		game.useUItimate();
		game.atack();
		
		System.out.println("-------마법사----------");
		wizard game2 = new wizard();
		game2.useUItimate();
		game2.atack();
		
		
//		System.out.println("====전사 전투====");
//		GameCharacter warrir = new Warrior();
//		warrir.fight();
//		System.out.println("\n====마법사 전투====");
//		GameCharacter wizard = new Wizard();
//		wizard.fight();
		
	}
	
	
	

}
