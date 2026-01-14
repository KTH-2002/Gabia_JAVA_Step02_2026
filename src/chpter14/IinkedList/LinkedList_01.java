package chpter14.IinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedList_01 {

	public static void main(String[] args) {
	ArrayList<String> listl = new ArrayList<String>();
	List<String> list2 = new LinkedList<String>();
		
	
	long startTime1;
	long endTime1;
	
	startTime1 =System.nanoTime();
	for(int i=0; i<10000; i++) {
		listl.add(0,String.valueOf(i));
	}
	endTime1=System.nanoTime();
	
	System.out.println("ArrayList 작업시간: "+ (endTime1+startTime1)+"ns");
	}
	long startTime2;
	long endTime2;
	
	startTime1 =System.nanoTime();
	for(int i=0; i<10000; i++) {
		list1.add(0,String.valueOf(i));
	}
	endTime1=System.nanoTime();
	
	System.out.println("ArrayList 작업시간: "+ (endTime1+startTime1)+"ns");

	}


