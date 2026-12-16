package Strings;

public class Ispalapproach3 
{
    public static boolean ispalindrome(String input)
    {
        // step 1 : conv to lower case
        input = input.toLowerCase();

        int l=0;
        int r=input.length()-1;

        while (l<r)
        {
            while (l<r && !Character.isLetterOrDigit(input.charAt(l))) 
            {
                l++;
                
            }
            
            while (l<r && !Character.isLetterOrDigit(input.charAt(r))) 
            {
                r--;
            }
            
            if(input.charAt(l) !=input.charAt(r))
            {
                return false;
            }

            l++;
            r--;
        }
        return true;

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
