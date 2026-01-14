package chpter12.warpper;

public class BoxingUnBoxingMain_02 {

	public static void main(String[] args) {
		Integer  obj1= new Integer(100); 
		Integer  obj2= new Integer(200); 
		Integer  obj3= Integer.valueOf(300); 
		
	Integer total=	obj1+obj2;
	Integer tota2 =	obj2+obj3;

	System.out.println("Integer total1:"+total);
	System.out.println("Integer total1:"+tota2);
	
	Integer obj=100;
	System.out.println("value: "+obj.intValue());//언박싱
	
int	value1 = obj1.intValue();
int	value2 = obj2.intValue();
int	value3 = obj3.intValue();

	
	}

}
