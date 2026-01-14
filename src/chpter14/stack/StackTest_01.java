package chpter14.stack;

import java.util.Stack;

public class StackTest_01 {

	public static void main(String[] args) {
		Object obj;
		Stack<Object> st = new Stack <Object>();
		if(st.empty()) {
			for(int i=0; i<3; i++) {
				st.push(new String ("hhii"+i));
				System.out.println("입력"+i+"번쨰"+st.peek());//차례대로 뽑기
			}
		}
		System.out.println(); //막줄 부터 출력
		System.out.println("현재 출력 데이터:"+st.pop()); //막줄 부터 출력
		System.out.println("현재 Top의 위치 "+st.peek());//차례대로 뽑기
		System.out.println(); //막줄 부터 출력
		System.out.println("현재 출력 데이터:"+st.pop()); //어디까지 출력 되는지 뽑기
		System.out.println("현재 Top의 위치"+st.peek());//차례대로 뽑기
		System.out.println("현재 출력 데이터:"+st.pop()); //어디까지 출력 되는지 뽑기
		
		st.push(new String ("everybody"));
		}

}