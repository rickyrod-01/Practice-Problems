package inheritance.person;

public class TestPersonHierarchy {

	public static void main(String[] args) {

		Student s1 = new Student();
		s1.setFirstName("Joe");
		s1.setLastName("Smith");
		s1.setEmail("jsmith@gmail.com");
		s1.setGpa(3.4);
		s1.setNumSemestersCompleted(3);
		System.out.println("The student created is " + s1);
		
		Teacher t1 = new Teacher();
		t1.setFirstName("James");
		t1.setLastName("Jones");
		t1.setEmail("jjones@gmail.com");
		t1.setSalary(100000.00);
		System.out.println("The teacher created is " + t1);
		
		// create an array that can hold any Person object
		Person[] personArray = new Person[4];
		personArray[0] = s1;
		personArray[1] = t1;
		personArray[2] = new Student();
		personArray[3] = new Teacher();
		
		System.out.printf("%nPrinting the array object . . . %n");
		System.out.println(personArray);
		
		System.out.printf("%nPrinting each element in the array . . .%n");
		// option 1 - traditional for loop
		for (int x = 0; x < personArray.length; x++) {
			System.out.println("Element " + x + " is " + personArray[x]);
		}
		System.out.println();
		// option 2 - enhanced for loop
		for (Person element : personArray) {
			System.out.println("Element is " + element);
		}
	}
}