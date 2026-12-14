import java.util.Scanner;

/** Scratch file used to test each SafeInput method. */
public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("getNonZeroLenString returned: " + name);

        int i = SafeInput.getInt(in, "Enter an integer");
        System.out.println("getInt returned: " + i);

        double d = SafeInput.getDouble(in, "Enter a double");
        System.out.println("getDouble returned: " + d);

        int ri = SafeInput.getRangedInt(in, "Enter an int", 1, 10);
        System.out.println("getRangedInt returned: " + ri);

        double rd = SafeInput.getRangedDouble(in, "Enter a double", 0.5, 10.0);
        System.out.println("getRangedDouble returned: " + rd);

        boolean yn = SafeInput.getYNConfirm(in, "Do you like Java?");
        System.out.println("getYNConfirm returned: " + yn);

        String m = SafeInput.getRegExString(in, "Enter an M number", "^(M|m)\\d{5}$");
        System.out.println("getRegExString returned: " + m);
    }
}