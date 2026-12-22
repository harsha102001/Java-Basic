package StringDpp;

public class Lastwordinalphabeticalorder 
{
    public static char lastWordInAlphabeticalOrder(char[] arr)
    {
        char n=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>n)
            {
                n=arr[i];
            }
        }
        return n;
    }

    public static char lastWordInAlphabeticalOrder(String str)
    {
        char n=str.charAt(0);
        for(int i=1;i<str.length();i++)
        {
            if(str.charAt(i)>n)
            {
                n=str.charAt(i);
            }
        }
        return n;
    }

    public static void main(String[] args) 
    {
        char[] arr={'D','O','G','S'};
        System.out.println(lastWordInAlphabeticalOrder(arr));

        String str="hello world";
        System.out.println(lastWordInAlphabeticalOrder(str));
    }
    
}
