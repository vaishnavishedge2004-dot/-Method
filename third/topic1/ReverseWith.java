package third.topic1;

public class ReverseWith {
	public String reverse(int n) {
		 int rev = 0;

	        while (n != 0) {
	            int r = n % 10;
	            rev = rev * 10 + r;
	            n = n / 10;
	        }

	        return String.valueOf(rev);
	}
}
