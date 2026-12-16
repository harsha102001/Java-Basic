package StringDpp;

public class Countofvowelsandconsonent 
{
    public static int[] countOfVowelsAndConsonent(char[] arr)
    {
        int vowelsCount=0;
        int consonentCount=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]=='A'||arr[i]=='E'||arr[i]=='I'||arr[i]=='O'||arr[i]=='U'||arr[i]=='a'||arr[i]=='e'||arr[i]=='i'||arr[i]=='o'||arr[i]=='u')
            {
                vowelsCount++;
            }
            else
            {
                consonentCount++;
            }
        }
        return new int[]{vowelsCount,consonentCount};
    }


    public static int[] countOfVowelsAndConsonentString(String s)
    {
        int vowelsCount=0;
        int consonentCount=0;

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='A'||s.charAt(i)=='E'||s.charAt(i)=='I'||s.charAt(i)=='O'||s.charAt(i)=='U'||s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u')
            {
                vowelsCount++;
            }
            else
            {
                consonentCount++;
            }
        }
        return new int[]{vowelsCount,consonentCount};
    }


    public static void main(String[] args)
    {
        // char[] arr={'a','p','p','l','e'};
        // int[] result=countOfVowelsAndConsonent(arr);
        String s="Apple";
        int[] result=countOfVowelsAndConsonentString(s);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
        System.out.println();
        
    }
    
}
