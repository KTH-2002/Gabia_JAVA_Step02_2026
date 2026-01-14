package chapter08;

public class Manger extends Employee{
	
	String department;
	
	public Manger(String name, int salary, String department) {
		super(name, salary);
		this.department =department;
	}
	
	

	@Override
	public void work() {
		System.out.println(name+"팀장이"+ department +"부서를 관리하고 있습니다.");
	}
	public void approveLeave(String employeeName) {
		System.out.println(name+"팀장이"+ employeeName+"부서의 휴가를 승인했습니다.");
	}
	}

