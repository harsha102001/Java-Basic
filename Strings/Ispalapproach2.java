package Strings;

public class Ispalapproach2 
{
    public static boolean ispalindrome(String input)
    {
        // step 1 : conv to lower case
        input = input.toLowerCase();

        //step 2: use string builder amd append, dont use extra string object for cleaning
        StringBuilder cleaned=new StringBuilder();

        for(int i=0;i<input.length();i++)
        {
            if(Character.isLetterOrDigit(input.charAt(i)));
            {
                cleaned.append(input.charAt(i));
            }
        }

        //Reverse
        StringBuilder reverse = new StringBuilder(cleaned);
        reverse.reverse(); 

        //compare
        return cleaned.toString().equals(reverse.toString());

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
