package third.topic1;

public class Mainclass {

	public static void main(String[] args) {
		 // Fibonacci
        new FibonaccWithout().display();
        new FibonacWith().display(8);

        // Even Odd
        new EvenOddWithout().check();
        new EvenOddWith().check(5);

        // Reverse
        System.out.println("Reverse: " + new ReverseWithout().reverse());
        System.out.println("Reverse: " + new ReverseWith().reverse(9876));

        // Palindrome
        System.out.println("Palindrome: " + new PalindromeWithout().check());
        System.out.println("Palindrome: " + new PalindromeWith().check(1221));

        // Star Pattern
        new StarWithout().print();
        new StarWith().print(3);

        // Prime
        System.out.println("Prime: " + new PrimeWithout().check());
        System.out.println("Prime: " + new PrimeWith().check(11));

        // MyInfo
        new MyInfoWithout().show();

        new MyInfoWith().show(
            "Vaishu", 20, "Female", "Pune", "Maharashtra", "India",
            "XYZ College", "ENTC", "2nd Year", "9876543210",
            "vaishu@gmail.com", "Dancing", "Java",
            "Black", "Developer");
    }
	}
   