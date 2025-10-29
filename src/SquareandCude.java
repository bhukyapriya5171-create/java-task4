public class SquareandCude {
	static int num = 5;
	
	public static int square() {
		return num*num;
	}
     public static void cube() {
    	  int sq = square();
    	  int cubeValue = sq *num;
    	  System.out.println("square of " + num +"=" +sq);
    	  System.out.println("cube of " +num+ " =" +cubeValue);
    	  
     }
	
	public static void main(String[] args) {
		cube();

	}

}
