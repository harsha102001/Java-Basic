package Strings;

public class Ispalapproach1
{
    public static boolean ispalindrome(String input)
    {
        input = input.toLowerCase();

        String cleaned="";

        for(int i=0;i<input.length();i++)
        {
            if(Character.isLetterOrDigit(input.charAt(i)));
            {
                cleaned=cleaned+input.charAt(i);
            }
        }

        //Reverse
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed = builder.reverse().toString();

        //compare
        return cleaned.equals(reversed);

    } 
    public static void testpalindrome(String input)
    {
        boolean answer = ispalindrome(input);

        System.out.println("Input= "+input);
        System.out.println("Output: "+answer);

    }
    public static void main(String[] args)
    {
        testpalindrome("Madam");
        testpalindrome("madam");
        testpalindrome("12321");
        testpalindrome("hello");
        testpalindrome("A man, a plan, a canal: Panama");
        testpalindrome("race a car");
        testpalindrome("A1@1a");

    }
    
}
