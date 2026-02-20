import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String msg) {
        super(msg);
    }
}

class NumberCheck {

    void ProcessInput(int num) throws NegativeNumberException {

        if (num < 0) {
            throw new NegativeNumberException("number should be positive");
        }

        else {
            System.out.println("Double value: " + (num * 2));
        }
    }
}

public class Q3_UserDefinedException {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NumberCheck obj = new NumberCheck();

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            obj.ProcessInput(num);
        }

        catch (NegativeNumberException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        sc.close();
    }
}