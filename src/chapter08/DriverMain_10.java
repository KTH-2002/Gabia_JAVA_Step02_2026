package chapter08;

public class DriverMain_10 {
public static void main(String[] args) {
	Driver driver = new Driver();
	Vehicle bus = new Bus(); 
	//driver.(new Bus());
	driver.drive(bus);
	driver.drive(new Taxi());
	Taxi taxi =new Taxi();
	taxi.run();
}
}
