import java.util.Scanner;
public class StringRotation
{
    static boolean rotations(String s1, String s2) // Method to check rotations of Strings s1,s2
    {
        int n = s1.length(); // length of s1 is stored in n

        for (int i = 0; i < n; ++i)
        {
            if (s1.equals(s2))
            {
                return true;
            }

            char last  = s1.charAt(s1.length() - 1); // gets last letter of s1 and store it in last
            s1 = last + s1.substring(0, s1.length() - 1); // rotating the s1 and then last is inserted at the front of s1
        }
        return false; // if conditions aren't met
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value for String s1: ");
        String s1 = sc.nextLine();

        System.out.print("Enter value for String s2: ");
        String s2 = sc.nextLine();

        boolean result = rotations(s1,s2);
        System.out.println("Therefore, the String rotations of s1 and s2 are "+result);
    }
}