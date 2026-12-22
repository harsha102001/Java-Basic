package StringDpp;

public class Palidrome 
{
    public static boolean isPalindrome(char[] arr)
    {
        int left=0;
        int right=arr.length-1;
        while(left<right)
        {
            if(arr[left]!=arr[right])
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isPalindrome(String str)
    {
        int left=0;
        int right=str.length()-1;
        while(left<right)
        {
            if(str.charAt(left)!=str.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) 
    {
        char[] arr={'r','a','c','e','c','a','r'};
        System.out.println(isPalindrome(arr));

        String str="racecar";
        System.out.println(isPalindrome(str));
    }
    
}
