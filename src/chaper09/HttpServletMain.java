package chaper09;

public class HttpServletMain {

	public static void main(String[] args) {
	method(new LoginService());
	method(new FileDownlosadService());

	}
	public static void method(HttpServlet a) {
		a.service();
	}

}
