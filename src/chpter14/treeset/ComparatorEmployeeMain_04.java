package chpter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import chapter08.Student;

public class ComparatorEmployeeMain_04 {

	public static void main(String[] args) {
List<Employeev> Employeev2 = new ArrayList<Employeev>();
		
Employeev2.add(new Employeev ("바밤바",20));
Employeev2.add(new Employeev ("조스바",10));
Employeev2.add(new Employeev ("누가바",35));
		
		
		Collections.sort(Employeev2, new NameCompartor());
		
		System.out.println("나이를 기준으로 오름 차순 정렬");
		for(Employeev empolyeev:Employeev2) {
			System.out.println(empolyeev);
		}
Collections.sort(Employeev2, new AgeComprartor());
		
		System.out.println("나이를 기준으로 내림 차순 정렬");
		for(Employeev empolyeev:Employeev2) {
			System.out.println(empolyeev);
		}
	}

}
