import java.util.Scanner;

public class Q1_ArrayException {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int arr[] = new int[4];

    try {
      System.out.println("Enter 5 numbers:");

      for (int i = 0; i <= 4; i++) {   // intentional mistake
        arr[i] = sc.nextInt();
      }
    }

    catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("Exception in thread \"main\" " + e);
    }

    sc.close();
  }
}