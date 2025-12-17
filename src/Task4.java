import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int userPick;
        int wristBand = 21;

        System.out.println("Enter your age: ");
        if (scan.hasNextInt()) {
            userPick = scan.nextInt();
            if (userPick >= wristBand) {
                System.out.println("You get a wristBand.");
                scan.nextLine();
                System.exit(0);
            } else if (userPick < wristBand) {
                System.out.println("You don't get a wristBand.");
                scan.nextLine();
                System.exit(0);
            } else {
                System.out.println("Error! Enter your age in Number: ");
                System.exit(0);
            }
        }
    }
}
