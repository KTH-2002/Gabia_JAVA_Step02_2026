package chapter15.treemap;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class TreeMapEmployeeMain_03 {

	public static void main(String[] args) {
		TreeMap<Integer, Employee> employemap = new TreeMap<Integer, Employee>();
		
	
//		Employee member1 = new Employee ("Alice", 30);
		Employee put = employemap.put(102,new Employee("Bob", 25));
		Employee put2 = employemap.put(104, new Employee("cr", 30));
		Employee put3 = employemap.put(105,new Employee("da", 28));
	

		System.out.println("== 학생 성적 출력(이름순 정렬)==");

		for (Entry<Integer, Employee> entry : employemap.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue());

		}
		String studentName="Bob";
		System.out.println("\n"+studentName+"의 성적"+studentName.get(studentName));
	}




	}


