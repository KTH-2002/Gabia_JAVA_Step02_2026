package chpter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {

	public void personMgr() {
		int select;
		Person p;

//Person personaArrayList = new Person (); x

//Person<String> Personlist = new Person<String>(); x

		// Person 객체들만 저장할 ArrayList 생성(Person)
		ArrayList<Person> personarr = new ArrayList<Person>();
		while (true) {

			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");
			Scanner scan = new Scanner(System.in);
			select = scan.nextInt();

			switch (select) {
			case 1: {
				p = new Person();
				System.out.print("이름 입력: ");
				p.setName(scan.nextLine());

				System.out.print("나이 입력: ");
				p.setAge(scan.nextInt());
				scan.nextLine(); // 엔터 제거

				System.out.print("전화번호 입력: ");
				p.setTel(scan.nextLine());

				personarr.add(p);
				System.out.println("회원가입 완료");
				break;

			}
			case 2: {
				System.out.print("삭제 할 정보:");
				String delName = scan.nextLine();


				for (int i = 0; i < personarr.size(); i++) {
					if (personarr.get(i).getName().equals(delName)) {
						personarr.remove(i);
						System.out.println(delName + "님의 정보 삭제 되었습니다");
						break;
					} else {
						if (i + 1 == personarr.size()) {
							System.out.println(delName + "님의 정보는 존재하지 않습니다");
						}
					}
				}
				break;
			}
			case 3: {
				Iterator<Person> it = personarr.iterator();
				
				while (it.hasNext()) {
					p = it.next();
					
					System.out.println("이름: " + p.getName());
					System.out.println("나이: " + p.getAge());
					System.out.println("전화번호: " + p.getTel());
				}
//				System.out.println("---정보를 검색합니다---");
//				System.out.print("검색할 이름: ");
//				String searchName = scan.nextLine();


				// ArrayList 순회
//				for (Person person : personarr) {
//					if (person.getName().equals(searchName)) {
//						System.out.println("이름: " + person.getName());
//						System.out.println("나이: " + person.getAge());
//						System.out.println("전화번호: " + person.getTel());
//						
//						System.out.println(searchName+": 검색하신 정보가 나왔습니다.");
//						break;
//					}else{
//					if (personarr.size()) {
//						System.out.println(searchName + "님의 정보는 존재하지 않습니다");
//					}
//
//				}
			break;

			}
			default:
				System.out.println("프로그램 종료");
				return;
			}
		}

	}
}
