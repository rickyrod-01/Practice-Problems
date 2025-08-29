package inheritance.person;

public class Student extends Person {

	private double gpa;
	private int numSemestersCompleted;

	public Student() {
		
	}
	
	public void setGpa(double in) {
		this.gpa = in;
	}
	
	public void setNumSemestersCompleted(int in) {
		this.numSemestersCompleted = in;
	}
	
	public double getGpa() {
		return this.gpa;
	}
	
	public int getNumSemestersCompleted() {
		return this.numSemestersCompleted;
	}
	
	public String toString() {
		String s = String.format(
			"%s gpa:%.2f numSemesters:%d",  
			super.toString(),
			this.getGpa(), this.getNumSemestersCompleted());
		return s;
	}
}