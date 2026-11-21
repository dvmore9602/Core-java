package Test;

public class Main {
	public static void main(String[] args) {
		Employees e = new Employees();
		e.setid(123);
		e.setName("Dnyanu");
		e.setsalary(50000.00);
		e.setage(25);
		e.setempExp(3);
		e.setempDept("IT");
		
		System.out.println("Id : " + e.getid());
		System.out.println("Name : " + e.getName());
		System.out.println("salary : " + e.getsalary());
		System.out.println("emp exprence : " + e.getempExp());
		System.out.println("Department : " + e.getempDept());
	}

}
