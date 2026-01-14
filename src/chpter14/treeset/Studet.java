package chpter14.treeset;

import chapter08.Student;

public class Studet implements Comparable<Student>{
private String name;
private int score;

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getScore() {
	return score;
}

public void setScore(int score) {
	this.score = score;
}

public Studet(String name, int score) {
	
	this.name = name;
	this.score = score;
}

@Override
public int compareTo(Student other) {
	// TODO Auto-generated method stub
	return Integer.compare(this.score, other.)*-1;
}


}
