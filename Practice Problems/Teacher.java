package inheritance.person;

public class Teacher extends Person{

	private double salary;

	public Teacher() {
		
	}
	
	public void setSalary(double in) {
		this.salary = in;
	}
	
	public double getSalary() {
		return this.salary;
	}
	
	public String toString() {
		String s = String.format(
			"%s salary:$%.2f", super.toString(), 
			this.getSalary());
		return s;
	}
}