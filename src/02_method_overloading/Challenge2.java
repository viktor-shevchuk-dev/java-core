public class Challenge2 {

    public static void main(String[] args) {
        String durationString = getDurationString(3945);
        System.out.println(durationString);
    }

    public static String getDurationString(int seconds) {
        if (seconds < 0) {
            return "invalid";
        }

        // int hours = seconds / 3600;
        // int remainingSecondsFromHour = seconds % 3600;
        // int minutes = remainingSecondsFromHour / 60;
        // int remainingSecondsFromMinute = remainingSecondsFromHour % 60;

        // return hours + "h " + minutes + "m " + remainingSecondsFromMinute + "s";

        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;

        return getDurationString(minutes, remainingSeconds);
    }

    public static String getDurationString(int minutes, int seconds) {
        if (minutes < 0 || seconds < 0) {
            return "invalid";
        }

        int hours = minutes / 60;
        int remainingMinutesFromHour = minutes % 60;

        int hoursFromPassedSeconds = seconds / 3600;
        int remainingSecondsFromHour = seconds % 3600;
        int minutesFromSeconds = remainingSecondsFromHour / 60;
        int remainingSecondsFromMinute = remainingSecondsFromHour % 60;

        int totalHours = hoursFromPassedSeconds + hours;
        int totalMinutes = remainingMinutesFromHour + minutesFromSeconds;
        int totalSeconds = remainingSecondsFromMinute;

        if (totalSeconds >= 60) {
            totalMinutes++;
            totalSeconds = totalSeconds - 60;
        }

        if (totalMinutes >= 60) {
            totalHours++;
            totalMinutes = totalMinutes - 60;
        }

        return totalHours + "h " + totalMinutes + "m " + totalSeconds + "s";
    }
}
