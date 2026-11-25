package ShapeExample;

public class Square implements Shape {
	int side = 4;

	@Override
	public void area() {
		System.out.println("Square area : "+ side * side);
		
	}
	

}
