// Change the date format from dd/04/yyyy to dd-Apr-yyyy

import java.util.Scanner;
public class DateFormat {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String date = sc.nextLine();
            String formattedDate = changeDateFormat(date);
            System.out.println(formattedDate);
        }
    }
    private static String changeDateFormat(String date) {
        String[] parts = date.split("/");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid date format");
        }
        String day = parts[0];
        String month = getMonthAbbreviation(parts[1]);
        String year = parts[2];
        return day + "-" + month + "-" + year;
    }
    private static String getMonthAbbreviation(String month) {
        return switch (month) {
            case "01" -> "Jan";
            case "02" -> "Feb";
            case "03" -> "Mar";
            case "04" -> "Apr";
            case "05" -> "May";
            case "06" -> "Jun";
            case "07" -> "Jul";
            case "08" -> "Aug";
            case "09" -> "Sep";
            case "10" -> "Oct";
            case "11" -> "Nov";
            case "12" -> "Dec";
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
    }
}