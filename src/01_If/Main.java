public class Main {
    public static void main(String[] args) {
        displayHighScorePositiion("player 1", calculateHighScorePosition(1500));
        displayHighScorePositiion("player 2", calculateHighScorePosition(1000));
        displayHighScorePositiion("player 3", calculateHighScorePosition(500));
        displayHighScorePositiion("player 4", calculateHighScorePosition(100));
        displayHighScorePositiion("player 5", calculateHighScorePosition(25));
    }

    public static void displayHighScorePositiion(String playerName, int playerPositionInHighScoreList) {
        System.out.println(playerName + " managed to get into position " + playerPositionInHighScoreList
                + " on the high score list");
    }

    public static int calculateHighScorePosition(int playerScore) {
        if (playerScore >= 1000) {
            return 1;
        } else if (playerScore >= 500) {
            return 2;
        } else if (playerScore >= 100) {
            return 3;
        } else {
            return 4;
        }
    }
}
