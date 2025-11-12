Here’s a collection of simple Java programs you can practice with.
Each program is complete, runnable, and includes input validation so you can compile and run them directly.

1. Hello World
Javapublic class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}


2. Check Even or Odd
Javaimport java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            return;
        }
        int num = sc.nextInt();
        System.out.println(num + " is " + (num % 2 == 0 ? "Even" : "Odd"));
        sc.close();
    }
}


3. Factorial of a Number
Javaimport java.util.Scanner;

public class Factorial {
    public static long factorial(int n) {
        if (n < 0) return -1; // invalid case
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int num = sc.nextInt();
        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println("Factorial of " + num + " = " + factorial(num));
        }
        sc.close();
    }
}


4. Check Prime Number
Javaimport java.util.Scanner;

public class PrimeCheck {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int num = sc.nextInt();
        System.out.println(num + (isPrime(num) ? " is Prime" : " is Not Prime"));
        sc.close();
    }
