package chpter14.treeset;

import java.util.Comparator;

public class NameCompartor implements Comparator<Employeev> {

	@Override
	public int compare(Employeev e1, Employeev e2) {
		
		 return e1.name().compareTo(e2.name());
	}

	
}
