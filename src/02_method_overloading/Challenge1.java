public class Challenge1 {
    public static void main(String[] args) {
        double centimeters1 = convertToCentimeters(5, 8);
        double centimeters2 = convertToCentimeters(68);
        System.out.println(centimeters1);
        System.out.println(centimeters2);

    }

    public static double convertToCentimeters(int inchesHeight) {
        return inchesHeight * 2.54;
    }

    public static double convertToCentimeters(int feetHeight, int inchesRemainingHeight) {
        int feetHeightInInches = 12 * feetHeight;
        return convertToCentimeters(feetHeightInInches + inchesRemainingHeight);
    }
}
