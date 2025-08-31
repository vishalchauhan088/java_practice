/*
Edge cases: switch with no break, default at top, switching on strings.
*/

public class SwitchEdgeCases {
    public static void main(String[] args) {
        String color = "red";
        switch (color) {
            default: System.out.println("Unknown color");
            case "red": System.out.println("Red"); break;
            case "blue": System.out.println("Blue"); break;
        }
    }
}