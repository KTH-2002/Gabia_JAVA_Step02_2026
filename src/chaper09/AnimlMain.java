package chaper09;

public class AnimlMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog dog = new Dog();
		Cat cat = new Cat();
		
		dog.sound();
		cat.sound();
		
		System.out.println();
		
		animlSound(new Dog());
		animlSound(new Cat());
			
			

	}
	public static void animlSound(Animal a) {
		a.sound();
	}
}
