package chaper10.Multilnterface;

public interface Inter_Meni1 {
	abstract String jajang();
	String jjambbong();
	
	default void show() {
		System.out.println("맛집~~!~");
	}
}
