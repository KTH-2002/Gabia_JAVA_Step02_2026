package chpter13;

public class General <T>{ //제네릭 오브젝트 타입 '<>'를 하면 오브젝트로 선언해줌
 	//오브젝트
	public void printArr(T[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(" " + arr[i]);
		}
		System.out.println();
	}
}
