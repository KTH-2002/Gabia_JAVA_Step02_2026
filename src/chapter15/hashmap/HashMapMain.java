package chapter15.hashmap;

import java.awt.Container;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapMain {

	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap <String,String>();
		//id key | 비번 value
		map.put("Spring", "123");
		map.put("Summer", "1234");
		map.put("Fall", "1245");
		map.put("winter", "12456");
		
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.println("아이디와 비밀번호를 입력하세요!");
			System.out.print("아이디 : ");
			
			
			String id= scan.next();
			
			if(map.containsKey(id)) {
				System.out.println("비밀번호: ");
				String pw=scan.next();
				
				if(map.get(id).equals(pw)) {
					System.out.println("로그인 성공");
					break;
				}else {
					System.out.println("비밀번호 미 일치");
					continue;
				}
				
			}else {
				System.out.println("입력하신 아이디는 존재하지 않습니다.");
			}
		}
			
		}
	}


