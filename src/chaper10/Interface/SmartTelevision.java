package chaper10.Interface;

public class SmartTelevision extends InterTest02 implements Remote, Searchable {

	private int volume;
	@Override
	public void search(String url) {
		// TODO Auto-generated method stub
		System.out.println(url+ "을 검색합니다");
	}

	@Override
	public void turnOn() {
		// TODO Auto-generated method stub
		System.out.println("TV를 켭니다");
	}

	@Override
	public void turnOff() {
		// TODO Auto-generated method stub
		System.out.println("TV를 끕니다");
	}

	@Override
	public void setVolume(int volume) {
		if(volume >Remote.MAX_VOLUME) {
			this.volume=Remote.MAX_VOLUME;
		}else if (volume <Remote.MIN_VOLUME) {
			this.volume=Remote.MIN_VOLUME;
		}else {
			this.volume=volume;
		}
		System.out.println("현재 TV 볼륨: "+ this.volume);
	}

}
