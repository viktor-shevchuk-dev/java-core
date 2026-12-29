public class FirstName {
    public static void main(String[] args) {
        System.out.println("Hello there!");

        boolean isAlien = false;

        if (isAlien == false) {
            System.out.println("It's not an alien!");
        }

        int topScore = 80;

        if (topScore < 100) {
            System.out.println("You got the high score!");
        }

        int secondTopScore = 81;

        if ((topScore > secondTopScore) && (topScore < 100)) {
            System.out.println("Greater than second top score and less than 100");
        }

        int ageOfClient = 20;

        String ageText = (ageOfClient >= 18) ? "Over Eighteen" : "Still a kid";

        System.out.println(ageText);

        // Challenge

        double firstNumber = 20.00;
        double secondNubmer = 80.00;

        double firstAndSecondNumsCalc = (firstNumber + secondNubmer) * 100.00;

        double firstAndSecondNumsCalc40Remainder = firstAndSecondNumsCalc % 40;

        boolean isZero = firstAndSecondNumsCalc40Remainder == 0.00;

        System.out.println(isZero);

        if (!isZero) {
            System.out.println("Got some remainder!");
        }

    }
}
