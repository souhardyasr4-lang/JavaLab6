import java.util.Scanner;

class InvalidHourException extends Exception {
    InvalidHourException(String msg) {
        super(msg);
    }
}

class InvalidMinuteException extends Exception {
    InvalidMinuteException(String msg) {
        super(msg);
    }
}

class InvalidSecondException extends Exception {
    InvalidSecondException(String msg) {
        super(msg);
    }
}

class Time {

    int h, m, s;

    void inputTime() throws InvalidHourException, InvalidMinuteException, InvalidSecondException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        h = sc.nextInt();

        System.out.print("Enter minutes: ");
        m = sc.nextInt();

        System.out.print("Enter seconds: ");
        s = sc.nextInt();

        if (h < 0 || h > 24)
            throw new InvalidHourException("hour is not greater than 24");

        if (m < 0 || m > 60)
            throw new InvalidMinuteException("minute is not greater than 60");

        if (s < 0 || s > 60)
            throw new InvalidSecondException("second is not greater than 60");

        System.out.println("Correct Time -> " + h + ":" + m + ":" + s);
    }
}

public class Q4_TimeException {

    public static void main(String[] args) {

        Time t = new Time();

        try {
            t.inputTime();
        }

        catch (InvalidHourException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        catch (InvalidMinuteException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        catch (InvalidSecondException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}