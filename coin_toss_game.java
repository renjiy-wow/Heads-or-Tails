public class coin_toss_game {
    // Constructor code here
    private int headsCount = 0;
    private int tailsCount = 0;
    private final int rounds = 3;

    public coin_toss_game() {
    }

    public void tossCoin() {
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
        if (headsCount > tailsCount) {
            System.out.println("You won!");
        } else if (tailsCount > headsCount) {
            System.out.println("You lost!");
        }
    }
}