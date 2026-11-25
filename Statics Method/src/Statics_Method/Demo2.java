package Statics_Method;

public class Demo2 {
	static void staticsMethod() {
		System.out.println("Statics Method");
	}
	void nonstaticsMethod() {
		System.out.println("Non Statics menthod");
	}
	
	public static void main(String[] args) {
		Demo2.staticsMethod();
		Demo2 d = new Demo2();
		d.nonstaticsMethod();
	}

}
