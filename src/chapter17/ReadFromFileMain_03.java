package chapter17;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class ReadFromFileMain_03 {

	public static void main(String[] args) {

		String filePath = "buffered_output.txt";
		String[] data = { "Hello, world!", "This is a test.", "Java I/O is interesting!" };

		try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {
			for (String line : data) {
				bw.write(line);
			}
			System.out.println("내용을 성공적으로 파일에 저장되었습니다");

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("ㄴㄴ" + e.getMessage());

		}

//--------------------------------------

		
		try (BufferedWriter reader = new BufferedWriter(new FileWriter(filePath))) {
			String line;
			
			System.out.println("내용을 성공적으로 파일에 저장되었습니다");
			
			while ((line=reader.readLine())!= null) {
				System.out.println(line);
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
	}

}
}