package third.topic1;

public class ReverseWithout {
	public String reverse() {
		  int n = 1234;  // you can change this number
	        int rev = 0;

	        while (n != 0) {
	            int r = n % 10;
	            rev = rev * 10 + r;
	            n = n / 10;
	        }

	        return String.valueOf(rev);
	    }
	}
