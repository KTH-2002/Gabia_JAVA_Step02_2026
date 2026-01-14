package chpter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import chapter08.Student;

public class ComprableStrudetMain_03 {

	public static void main(String[] args) {

		List<Student> students = new ArrayList<Student>();
		
		students.add(new Studet ("Alice",85));
		students.add(new Studet ("asda",50));
		students.add(new Studet ("asd",40));
		//stident 어레이리스트, 부모 만 쓰고 오버라이딩 x 객체 선언
		
		Collections.sort(students, new Comparator());
		
		System.out.println("학생들의 점수를 기준으로 오름 차순 정렬");
		for(Student student:students) {
			System.out.println(student);
		}
		

	}

}
