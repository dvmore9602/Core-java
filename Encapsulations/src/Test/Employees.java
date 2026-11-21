package Test;

public class Employees {
	private int id;
	private String Name;
	private double salary;
	private int age;
	private int empExp;
	private String empDept;
	
	
	public int getid() {
		return id;
		
	}
	public void setid(int Id) {
		this.id= Id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		this.Name = name;
		
	}
	public double getsalary() {
		return salary;
	}
	public void setsalary(double Salary) {
		this.salary = Salary;
	}
	public int getage() {
		return age;
	}
	public void setage(int Age) {
		this.age = Age;
	}
	public int getempExp() {
		return empExp;
	}
	public void setempExp(int EmpExp) {
		this.empExp = EmpExp;
	}
	public String getempDept() {
		return empDept;
	}
	public void setempDept(String EmpDept) {
		this.empDept = EmpDept;
	}
}
