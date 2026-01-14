package chapter08;

public class ChildMain {

	public static void main(String[] args) {
		Child child = new Child();
		
		child.method1(); //부모꺼
		child.method2();//자식
		child.method3();//자식
		 System.out.println();
		 
		 Parent parent1=child;
		 parent1.method1();
		 parent1.method2();
		 System.out.println();
		 
		 Parent parent2= new Parent();		 
		 parent1.method1();
		 parent1.method2();
	}

}
