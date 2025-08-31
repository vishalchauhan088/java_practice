/*
Switch statement with enum.
*/

enum Day { MON, TUE, WED }

public class SwitchWithEnum {
    public static void main(String[] args) {
        Day day = Day.TUE;
        switch (day) {
            case MON: System.out.println("Monday"); break;
            case TUE: System.out.println("Tuesday"); break;
            case WED: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }
    }
}