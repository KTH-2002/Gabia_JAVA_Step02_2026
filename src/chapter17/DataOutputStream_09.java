package chapter17;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class DataOutputStream_09 {
public static void main(String[] args) {
	String FilePath = "datastrem_output.dat";
	
	try(DataOutputStream dos= new DataOutputStream(new FileOutputStream(FilePath))) {
		dos.writeUTF("Hello, DataOutpuStream!");
		dos.writeInt(123);
		dos.writeDouble(1.5);
		System.out.println("데이터 성공적");
		
	}catch (Exception e) {
		e.printStackTrace();
	}
	
	try(DataInputStream dis= new DataInputStream(new FileInputStream(FilePath))) {
		String message=dis.readUTF();

		int number =dis.readInt();
		double deciml=dis.readDouble();
		System.out.println("데이터 성공적");
		System.out.println("me"+message);
		System.out.println("num"+number);
		System.out.println("dec"+deciml);
		
	}catch (Exception e) {
		e.printStackTrace();
	}
}
}
