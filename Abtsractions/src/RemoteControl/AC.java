package RemoteControl;

public class AC implements Remote{

	@Override
	public void turnOn() {
		System.out.println("AC On");
		
	}

	@Override
	public void turnOff() {
		System.out.println("AC off");
		
	}

}
