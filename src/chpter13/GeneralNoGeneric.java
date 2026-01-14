package chpter13;

public class GeneralNoGeneric {
	public void printIntArr(Integer[]arr) {
		for(int i = 0; i <arr.length; i++) {
			System.out.println(" "+ arr[i]);
		}
		System.out.println();
	}
		public void printIntArr(Double[]arr) {
			for(int i = 0; i <arr.length; i++) {
				System.out.println(" "+ arr[i]);
			}
			System.out.println();
		}
			public void printIntArr(Character[]arr) {
				for(int i = 0; i <arr.length; i++) {
					System.out.println(" "+ arr[i]);
				}
				System.out.println();
			
	}
}
