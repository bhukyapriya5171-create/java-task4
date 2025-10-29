
 class Totalcalculaton {
    static int sub1=85;
    static int sub2=90;
    static int sub3=80;
    
    public static void totalMarkS() {
    	int total = sub1 + sub2 + sub3;
    	System.out.println("total Marks: " +total);
    }
     public static void averageMarks() {
    	 int avg =(sub1 +  sub2 + sub3)/3;
    	 System.out.println("Average marks:" +avg);
    }
     
    
     public static void main(String[] args) {
		   totalMarkS();
		   averageMarks();
		   
	}

}