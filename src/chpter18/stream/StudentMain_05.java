package chpter18.stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;import chapter15.treemap.TreeMapStudentScoreMain_01;

public class StudentMain_05 {
public static void main(String[] args) {
	
	Student[] stuArr = { new Student(1, "홍길동", 85), new Student(2, "이범석", 77), new Student(3, "김홍석", 84),
			new Student(4, "최민호", 56), new Student(5, "김수정", 66), new Student(6, "최혜진", 79) };
	
	//학생 이름 만 추출 후 리스트에 저장
	
	List<String> names = Stream.of(stuArr)
	.map(Student::getName)
	.collect(Collectors.toList());
	System.out.println(names);
	
	
	List<Integer> abc = Stream.of(stuArr)
			.map(Student::getEng)
			.collect(Collectors.toList());
			System.out.println(abc);
			
			List<String> score70 = Stream.of(stuArr)
			.filter(s->s.getEng()>=70)
			.map(Student::getName)
			.collect(Collectors.toList());
			System.out.println(score70);
}
}
