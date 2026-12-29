public class Main {
    public static void main(String[] args) {
        int newScore = calculateScore("Tim", 500);

        calculateScore(75);
        calculateScore();
    }

    public static int calculateScore(String playerName, int score) {
        System.out.println("Player " + playerName + " scored " + score + " points ");

        return score * 1000;
    }

    public static int calculateScore(int score) {
        return calculateScore("Anon", score);
    }

    public static void calculateScore() {
        System.out.println("nth to calc");
    }
}
