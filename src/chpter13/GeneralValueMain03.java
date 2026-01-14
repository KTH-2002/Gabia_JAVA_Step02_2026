package chpter13;

public class GeneralValueMain03 {

	public static void main(String[] args) {
		GeneralValue<String> v1= new GeneralValue<String>();
		v1.setValue("100");
System.out.println(v1.getValue());

GeneralValue<Character> v2 = new GeneralValue<Character>();
v2.setValue('A');
System.out.println(v2.getValue());

GeneralValue<Integer> v3 = new GeneralValue<Integer>();
v3.setValue(100);
System.out.println(v3.getValue());

GeneralValue<Double> v4 = new GeneralValue<Double>();
v4.setValue(3.141592);
System.out.println(v4.getValue());
	}

}
