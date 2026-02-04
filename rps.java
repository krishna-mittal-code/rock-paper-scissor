import java.util.Random;
import java.util.Scanner;

public class rps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("Welcome to the game");
        System.out.println("Press:\n1 for Rock\n2 for Paper\n3 for scissor");
        System.out.println("Lets start the game:\n");
        String choice = "yes";
        
        while (choice.equalsIgnoreCase("yes")) {
            int score = 0;
            for (int i = 0; i <= 5; i++) {
                System.out.println("Enter your choice:");
                int user_ch = sc.nextInt();
                int comp_ch = r.nextInt(1, 4);
                if (user_ch < 1 || user_ch > 3) {
                    System.out.println("Invalid choice! Try again.");
                    i--;
                    continue;
                }
                if (user_ch == comp_ch) {
                    System.out.println("Draw");
                } else if ((user_ch == 1)) {
                    if (comp_ch == 2) {
                        System.out.println("Oops! computer gets the point.");

                    } else {
                        System.out.println("Yay!! you get the point.");
                        score++;
                    }
                } else if ((user_ch == 2)) {
                    if (comp_ch == 1) {
                        System.out.printf("Oops! computer gets the point.%d",comp_ch);

                    } else {
                        System.out.printf("Oops! computer gets the point.%d",comp_ch);
                    }

                } else if ((user_ch == 3)) {
                    if (comp_ch == 1) {
                        System.out.printf("Oops! computer gets the point.%d",comp_ch);

                    } else {
                        System.out.println("Yay!! you get point..");
                        score++;
                    }

                }
            }
            System.out.printf("Your score is %d\n", score);
            System.out.println("Do you want to play Again?(yes or no)");
            sc.nextLine();
            choice = sc.nextLine();

        }

    }
}