package third.topic1;

public class PrimeWithout {

	public String check() {
		 int n = 11;  // you can change this number
	        int count = 0;

	        for (int i = 1; i <= n; i++) {
	            if (n % i == 0) {
	                count++;
	            }
	        }

	        if (count == 2) {
	            return n + " is Prime";
	        } else {
	            return n + " is Not Prime";
	        }
	}
}
