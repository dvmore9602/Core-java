package ShapeExample;

public class Circle implements Shape{
	double redius= 5;
	

	@Override
	public void area() {
		double result = 3.14 * redius * redius;
		System.out.println("Circle area : " + result);
		
		
	}

}
