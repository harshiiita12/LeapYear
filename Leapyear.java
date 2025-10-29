import java.util.Scanner;
public class Leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a year: ");
        int year = sc.nextInt();

        boolean Century = (year % 100 == 0);
        boolean Leap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

        if (Leap && Century) {
            System.out.println("Leap Century Year");
        } else if (Century) {
            System.out.println("Century Year");
        } else if (Leap) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Ordinary Year");
        }

        sc.close();
    }
}
