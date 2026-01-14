package chapter07;

import java.util.Scanner;

public class Tour_04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in) ;
			System.out.println("관광객 수: ");
			int n =scan.nextInt();

			//초기화를 통해서 참조 메모리 확보(Guide의 객체 갯수)
			//Guide.geset[0]~guide.guset[4]
			
			
			Guide guide = new Guide(n);
			
			System.out.println();
			System.out.println("관광객 등록: ");
			//이름 성별		
			for(int i=0; i<n;i++) {
				System.out.println((i+1)+". 이름:");
				String name=scan.next();
				guide.guset[i].setName(name);
			}
			for(int i=0; i<n;i++) {
				System.out.println((i+1)+". 성별:");
				String gender=scan.next();
				guide.guset[i].setGender(gender);
			}

			System.out.println();
			
			while(true) {
				System.out.println("1. 관광객 정보");
				System.out.println("2. 목적지 변경");
				System.out.println("3. 종료");
				System.out.println("선택 >>");
				
				int select = scan.nextInt();
				
				switch (select) { 
				case 1:
				    for(int i = 0; i < n; i++) {
				        System.out.println((i+1) + ". 이름: " + guide.guset[i].getName());
				        System.out.println((i+1) + ". 성별: " + guide.guset[i].getGender());
				        System.out.println((i+1) + ". 목적지: " + Guide.point);
				    }
				    break;

			
				case 2: 
				System.out.println("어디로 변경하시겠습니까?");
				Guide.point=scan.next();
				System.out.println(guide.point+"로 목적지가 변경 되었습니다.");
				System.out.println("-------------------------------------------");
					break;
					
				case 3: 
				System.out.println("종료");
				
				}
				break;
					
					
			}

	}
}
