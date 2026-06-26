import java.util.Scanner;
public class coin_toss_game {
    // Constructor code here
    private int headsCount = 0;
    private int tailsCount = 0;
    private final int rounds = 3;
    private String name;

    public coin_toss_game() {
    }

    public void tossCoin() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Who are you?");
        System.out.print("> ");
        name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.println("Tossing the coin ...");
        for (int i = 1; i <= rounds; i++) {
            if (Math.random() < 0.5) {
                System.out.println("Round " + i + ": Heads");
                headsCount++;
            } else {
                System.out.println("Round " + i + ": Tails");
                tailsCount++;
            }
        }
    }

    public void displayResults() {
        System.out.println("Heads: " + headsCount + ", Tails: " + tailsCount);
        if(headsCount > tailsCount) {
            System.out.println(name + " won!");
        } else if(tailsCount > headsCount) {
            System.out.println(name + " lost!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}