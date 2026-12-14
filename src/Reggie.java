import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String ssn = "";
        String mNumber = "";
        String choice = "";

        ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        mNumber = SafeInput.getRegExString(in, "Enter your UC M number (M#####)", "^(M|m)\\d{5}$");
        choice = SafeInput.getRegExString(in, "Menu: Open, Save, View, Quit [O S V Q]", "^[OoSsVvQq]$");

        System.out.println("\nSSN: " + ssn);
        System.out.println("M number: " + mNumber);
        System.out.println("Menu choice: " + choice);
    }
}
