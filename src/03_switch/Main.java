public class Main {
    public static void main(String[] args) {
        int switchValue = 4;

        switch (switchValue) {
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("It was 3, 4 or 5");
                break;
            default:
                System.out.println("default one");
        }
    }

}
