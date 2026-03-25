package third.topic1;

public class PrimeWith {

	public String check(int n) {
		 if (n <= 1) {
	            return n + " is Not Prime";
	        }

	        for (int i = 2; i <= n / 2; i++) {
	            if (n % i == 0) {
	                return n + " is Not Prime";
	            }
	        }

	        return n + " is Prime";
	}
}
