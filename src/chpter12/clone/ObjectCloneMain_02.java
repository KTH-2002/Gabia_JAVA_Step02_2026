package chpter12.clone;

public class ObjectCloneMain_02 {

	public static void main(String[] args) throws CloneNotSupportedException {
	Circle circle = new Circle(10, 20, 30);         
	Circle circle2 =(Circle)circle.clone();
	
	
	System.out.println(circle);
	System.out.println(circle2);
	
	
	//해시코드
	System.out.println(System.identityHashCode(circle));
	System.out.println(System.identityHashCode(circle2));
	}

}
