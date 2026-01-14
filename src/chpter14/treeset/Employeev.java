package chpter14.treeset;

//record: 멤버변수 선언,생성자, getter/setter
public record Employeev (String name, int age) {

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return name+":"+age;
	}

}
