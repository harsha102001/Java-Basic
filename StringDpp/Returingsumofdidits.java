package StringDpp;

public class Returingsumofdidits 
{
    public static int sumOfDigits(char[] arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>='0' && arr[i]<='9')
            {
                sum+=arr[i]-'0';
            }
        }
        return sum;
    }

    public static int sumOfDigits(String str)
    {
        int sum=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)>='0' && str.charAt(i)<='9')
            {
                sum+=str.charAt(i)-'0';
            }
        }
        return sum;
    }

    public static void main(String[] args) 
    {
        char[] arr={'1','2','a','4','5'};
        System.out.println(sumOfDigits(arr));

        String str="12345";
        System.out.println(sumOfDigits(str));
    }
    
}
