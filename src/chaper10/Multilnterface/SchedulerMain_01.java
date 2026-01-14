package chaper10.Multilnterface;

import java.util.Scanner;

public class SchedulerMain_01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			// 방법2(String)
						// String mun=scan.nextLine();
						// int ch=mun.charAt(0); // ASCII(문자) 즉 int(숫자)

			char input = scan.next().toUpperCase().charAt(0);
			int ch = (int) input;
			LeastJob leastJob = new LeastJob();
			PriorityAllocation priorityAllocation = new PriorityAllocation();

			int asd = 0;
			switch (input) {
			case 'R':
			case 'r':
				leastJob.getNextCall();
				break;

			case 'L':
			case 'l':
				leastJob.sendCallToAgent();
				break;

			case 'P':
			case 'p':
				priorityAllocation.sendCallToAgent();
				break;

			case 'S':
			case 's':
				priorityAllocation.getNextCall();
				break;

			default:
				System.out.println("오류 잘못 된 접근");
				return;
			}
			System.out.println();

		}
	}
}
