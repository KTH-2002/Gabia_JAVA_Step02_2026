package chapter17;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;
import java.util.Scanner;

public class WriteToFile_01 {

	public static void main(String[] args) throws IOException {
		Scanner scan = new Scanner(System.in);

		System.out.print("파일에 저장할 내용을 입력하세요: ");
		String content = scan.nextLine();
		
	
		
		try 	(BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
			
			writer.write(content);
			System.out.println("내용이 파일에 저장되었습니다");
		}catch (Exception e) {
			e.printStackTrace();
			System.out.println("ㄴㄴ"+e.getMessage());
			
		}finally {
			scan.close();
		}
	}

}
