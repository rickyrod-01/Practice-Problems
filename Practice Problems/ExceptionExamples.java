import java.util.Scanner;

public class ExceptionExamples {
	
	private static final int NO_EXCEPTION = 0;
	private static final int RUNTIME_EXCEPTION = 1;
	private static final int EXCEPTION = 2;
	private static final int STRING_INDEX_OUT_OF_BOUNDS_EXCEPTION = 3;

	private static int simulationCount = -1;
	
	private static Scanner input = new Scanner(System.in);
	
	public static void main(String[] args) {
		while(true) {	
		
			example1();
			
			try {
				example2();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
			
			try {
				example3();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
			
			try {
				example4();
			} catch (Exception e) {
				e.printStackTrace(System.out);
			}
		} 
	}
	
	public static void example1() {
		
		try {
			printStringInfo();
			
		} catch (StringIndexOutOfBoundsException oobe) {
			oobe.printStackTrace(System.out);
		} catch (RuntimeException re) {
			re.printStackTrace(System.out);
		} catch (Exception e) {
			e.printStackTrace(System.out);
		} 
	}
	
	public static void example2() 
		throws StringIndexOutOfBoundsException, RuntimeException, Exception {
		
		printStringInfo();
	}
	
	public static void example3() throws Exception {
		
		printStringInfo();
	}
	
	public static void example4() throws Exception {
		
		try {
			printStringInfo();
			
		} catch (StringIndexOutOfBoundsException oobe) {
			oobe.printStackTrace(System.out);
			throw oobe;
		} catch (RuntimeException re) {
			re.printStackTrace(System.out);
			throw re;
		} catch (Exception e) {
			e.printStackTrace(System.out);
			throw e;
		} 
	}
	
	public static void printStringInfo() throws Exception {
		
		simulationCount++;
		
		System.out.println("Simulation count is " + simulationCount);
		System.out.print("Enter a string: ");
		String s = input.nextLine();
		
		if (simulationCount % 4 == STRING_INDEX_OUT_OF_BOUNDS_EXCEPTION) {
			// bad code - out of bounds
			System.out.println("Letter at index " + s.length() 
				+ " is " + s.charAt(s.length()));
		} else {
			// good code
			System.out.println("Letter at index " + (s.length() - 1)
					+ " is " + s.charAt(s.length()-1));
		}
		exceptionStub();
	}
	
	// simulate an exception
	public static void exceptionStub() throws Exception {
		if (simulationCount % 4 == NO_EXCEPTION)
			return;
		else if (simulationCount % 4 == RUNTIME_EXCEPTION)
			throw new RuntimeException("Simulated RuntimeException");
		else if (simulationCount % 4 == EXCEPTION)
			throw new Exception("Simulated Exception");
	}
}