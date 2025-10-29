public class simpleInterest {
	static int principal = 5000;
	static int rate = 5;
	static int time = 2;
	
	
	public static void calculateInterest() {
		 int interest =(principal * rate *time)/ 100;
		 System.out.println("simple Interst: " + interest);
	}
	
	public static void main(String[] args) {
		calculateInterest();
	}
	

}
