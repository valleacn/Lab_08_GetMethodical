public class CtoFTableDisplay
{
    public static void main(String[] args)
    {
        System.out.printf("%10s %12s\n", "Celsius", "Fahrenheit");
        System.out.println("-----------------------");
        for (int c = -100; c <= 100; c++)
        {
            System.out.printf("%10d %12.1f\n", c, CtoF(c));
        }
    }

    public static double CtoF(double Celsius)
    {
        return Celsius * 9.0 / 5.0 + 32;
    }
}
