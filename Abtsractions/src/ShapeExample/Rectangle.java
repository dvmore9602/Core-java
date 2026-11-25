package ShapeExample;

public class Rectangle implements Shape {
	int length = 10;
	int width = 12;
	

	@Override
	public void area() {
     System.out.println("Rectangle area: " + (length * width));
		
	}

}
