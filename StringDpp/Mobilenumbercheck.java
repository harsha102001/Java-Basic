package StringDpp;

public class Mobilenumbercheck 
{
    public static boolean isValidMobileNumber(char[] arr)
    {
        if(arr.length!=10)
        {
            return false;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<'0' || arr[i]>'9')
            {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidMobileNumber(String str)
    {
        if(str.length()!=10)
        {
            return false;
        }
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)<'0' || str.charAt(i)>'9')
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) 
    {
        char[] arr={'9','8','7','6','5','4','3','2','1','0'};
        System.out.println(isValidMobileNumber(arr));

        String str="9876543210";
        System.out.println(isValidMobileNumber(str));
    }
    
}
