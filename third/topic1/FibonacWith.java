package third.topic1;

public class FibonacWith {

	public void display(int n) {
		int a = 0, b = 1, c;

        System.out.print("Fibonacci: " + a + " " + b);
        for (int i = 2; i < n; i++) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
        System.out.println();
    }
		
	}

