package third.topic1;

public class StarWith {

	public void print(int rows) {
		
		 for (int i = 1; i <= rows; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	}
}
