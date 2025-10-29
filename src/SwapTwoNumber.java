public class SwapTwoNumber {
	static int x=10;
	static int y=20;
	public static void swap() {
		int temp;
		temp=x;
		x=y;
		y=temp;
		System.out.println("After swapping:");
		System.out.println("x=" +x);
		System.out.println("y=" +y);
	}

	public static void main(String[] args) {
		System.out.println("Before swapping:");
		System.out.println("x =" +y);
		System.out.println("y="  +x);
		swap();

	}

}
