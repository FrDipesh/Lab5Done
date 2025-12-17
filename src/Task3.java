import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String userPick;

        System.out.println("Enter your party, D for Democrat, R for Republican, I for Independent: ");
        if (scan.hasNextLine()) {
            userPick = scan.nextLine();
            if (userPick.equalsIgnoreCase("i")) {
                System.out.println("You get an Independent Person.");
                System.exit(0);
            } else if (userPick.equalsIgnoreCase("r")) {
                System.out.println("You get a Republican Elephant.");
                System.exit(0);
            } else if (userPick.equalsIgnoreCase("d")) {
                System.out.println("You get a Democratic Donkey.");
                System.exit(0);
            } else {
                System.out.println("Error! Enter [D] for Democrat, [R] for Republican, [I] for Independent: ");
                System.exit(0);
            }
        }
    }
}
