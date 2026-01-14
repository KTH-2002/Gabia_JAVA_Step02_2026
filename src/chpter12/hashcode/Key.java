package chpter12.hashcode;

public class Key {
	public int number;
	public String name;
	public int addr;
	
	
	
	
	
	public Key(int number) {
		
		this.number = number;
	}
	public Key(String name) {
		
		this.name = name;
	
		public int hashcode() {
			return number;
		}
		@Override
		public boolean equals(Object obj) {
			if(obj instanceof key) {
				key comprekey = (key)obj;
				if(this.number==comprekey.number) {
					
				}
			}
			return super.equals(obj);
		}
}
}