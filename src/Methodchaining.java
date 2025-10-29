
public class Methodchaining  {
	static int a = 20;
    static int b = 30;


    static int sum() {
        int result = a + b;
        System.out.println("Sum: " + result);
        return result; 
    }

			 
			
		
	 static void average () {
		 int s=sum();
		 double avg=s/2.0;
		 System.out.println("average:" +avg);
  }
	public static void main(String[] args) {
		average();
	}
	 

}
