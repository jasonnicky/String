import java.util.Scanner;

public class PalindromeJava{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the characters to form a string and I'll tell you if it's a palindrome:");
        String p = sc.nextLine();

        //Removing spaces \\s+ and LowerCase
        p = p.replaceAll("\\s+","").toLowerCase(); // replaceAll("\\s+","") removes whitespaces

        int i=0;
        int j = p.length()-1;
        boolean isPalindrome = true; // defaulting the flag to true

        while(i<j)
        {
            if (p.charAt(i)!= p.charAt(j))
            {
                isPalindrome = false;
                break; // we leave as soon as we find a mismatch
            }
            i++;
            j--;
        }

        if (isPalindrome)
            System.out.println("The given I/P \""+p+"\" is a palindrome");
        else
            System.out.println("The given I/P \""+p+"\" is NOT a palindrome");
    }
}