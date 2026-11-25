package RemoteControl;

public class Main {
	public static void main(String[] args) {
		Remote t = new TV();
		t.turnOn();
		t.turnOff();

	Remote a = new AC();
	a.turnOn();
	a.turnOff();
	
	}

}
