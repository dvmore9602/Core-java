package Practice;

public class Main {
	public static void main(String[] args) {
		
////		  1) Document
//		Document d = new Document();
//		d.print();
		
////		2) Animal
		
//		Disptch 
		
//		Animal d = new Dog();
//		d.sound();
//		Animal c = new Cat();
//		c.sound();
		
//////		3).Calculators
//
//		Calculator  a = new Additions() ;
//		a.calcultor();
//		
//		Calculator s =  new Substrction();
//		s.calcultor();
//		
//		Calculator m = new Multiplication();
//		m.calcultor();
//		
//		Calculator d = new Divisiion();
//		d.calcultor();
//		
		
////		4) Vehicle
//		Vehicle  c = new Car();
//		c.Start();
//		Vehicle b = new Bike();
//		b.Start();
		
////		5 ). Mobile
//		
//		Mobile s = new Samsung ();
//		s.call();
//		s.message();
		
		
////		6). Employe
//		Employe d = new Developer();
//		d.work();
//		Employe m = new Manager();
//		m.work();
		
////		7). PAyment
//		
//		Payment u  = new UPI();
//		u.pay();
//		Payment c = new CrediteCard();
//		c.pay();
//		Payment d = new DebitCard();
//		d.pay();
		
////		8). Drawables
//		
//		Drawable c  = new Circle();
//		c.draw();
//		Drawable r = new Rectangle();
//		r.draw();
		
		
//		9).Bank
		
		Bank s = new SBI();
		System.out.println("SBI interset : " + s.getInterestRate() + " %");
		
		Bank h = new HDFC();
		System.out.println("HDFC Interest : " + h.getInterestRate()+ "%"); 
		
		Bank i = new ICICI();
		System.out.println("ICICI interest :" + i.getInterestRate()+ "%");
		
	}
	

}
