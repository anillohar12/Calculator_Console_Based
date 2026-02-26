import java.util.Scanner;

class Calculator {

    static void add(int a, int b) {
        System.out.println("Result = " + (a + b));
    }

    static void subtract(int a, int b) {
        System.out.println("Result = " + (a - b));
    }

    static void multiply(int a, int b) {
        System.out.println("Result = " + (a * b));
    }

    static void divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            System.out.println("Result = " + (a / b));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add");
            System.out.println("2.Subtract");
            System.out.println("3.Multiply");
            System.out.println("4.Divide");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Thank You");
                break;
            }

            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            switch (choice) {
                case 1: add(a, b); break;
                case 2: subtract(a, b); break;
                case 3: multiply(a, b); break;
                case 4: divide(a, b); break;
                default: System.out.println("Invalid Choice");
            }
            sc.close();
        }
    }
}

