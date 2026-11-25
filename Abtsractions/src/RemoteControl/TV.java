package RemoteControl;

public class TV implements Remote {

	@Override
	public void turnOn() {
		System.out.println("TV On ..");
		
	}

	@Override
	public void turnOff() {
		System.out.println("TV off");
		
	}
	

}
