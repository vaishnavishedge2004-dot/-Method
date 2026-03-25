package third.topic1;

public class PalindromeWith {

	public String check(int n) {
		  int rev = 0, temp = n;

	        while (n != 0) {
	            int r = n % 10;
	            rev = rev * 10 + r;
	            n = n / 10;
	        }

	        if (temp == rev) {
	            System.out.println(temp + " is Palindrome");
	        } else {
	            System.out.println(temp + " is Not Palindrome");
	        }
		return null;
	}
}
