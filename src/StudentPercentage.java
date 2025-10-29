public class StudentPercentage {
     static int marks1=78;
     static int marks2=85;
     static int marks3=90;
     public static int total() {
    	int totalMarks= marks1+marks2+marks3;
     return totalMarks;
     }
     public static void percentage() {
    	 int  totalMarks = total();
    	 double percent =(totalMarks/300.0) *100;
    	 System.out.println("Total Marks:" +totalMarks);
    	 System.out.println("percentage:" +percent +"%");
    	 
     }
	public static void main(String[] args) {
		percentage();		

	}

}
