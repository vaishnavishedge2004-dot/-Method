package third.topic1;

public class FibonaccWithout {
	public void display() {
		int n = 10;   // number of terms
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b);

        for (int i = 2; i < n; i++) {
            int c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }

        System.out.println(); // for next line
	}

}
