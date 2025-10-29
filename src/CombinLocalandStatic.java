public class CombinLocalandStatic {
     static int rate =10;
     public static  void calculatAmount() {
    	 int amount = 500;
    	 int total = amount +rate;
    	 System.out.println("Total Amount:" +total);
     }
     
	public static void main(String[] args) {
		calculatAmount();
	    	 
	}

}
