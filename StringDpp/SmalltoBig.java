package StringDpp;

public class SmalltoBig 
{
    public static char[] smallToBig(char[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>='a' && arr[i]<='z')
            {
                arr[i]=(char)(arr[i]-32);
            }
        }
        return arr;
    }
    public static void main(String[] args)
    {
        char[] arr={'a','b','c','d','e'};
        char[] ans=smallToBig(arr);
        System.out.println(ans);
    }
    
}
