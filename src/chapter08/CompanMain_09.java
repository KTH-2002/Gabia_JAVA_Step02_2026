package chapter08;

public class CompanMain_09 {
	


	    public static void main(String[] args) {

	        // Employee 객체 생성 후 메소드 사용
	        Employee emp = new Employee("asd", 1);
	        emp.work();
	        emp.getInfo();

	        // Manger 객체 생성 후 메소드 사용
	        Manger emp2 = new Manger("팀장", 5000, "개발");
	        emp2.work();
	        emp2.getInfo();
	        emp2.approveLeave("asd");

	        // 상속개념이 보이게 객체 생성(업캐스팅) 후 메소드 사용
	        Employee emp3 = new Manger("업캐스팅팀장", 6000, "기획");
	        emp3.work();
	        emp3.getInfo();

	        // emp3.approveLeave("asd"); // ❌ (Employee 타입이라 보이지 않음)
	    }
	}

	

