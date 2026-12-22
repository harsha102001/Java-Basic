package StringDpp;

public class Removeofovels 
{
    public static char[] removeOfVowels(char[] arr)
    {
        String result="";
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!='a' && arr[i]!='e' && arr[i]!='i' && arr[i]!='o' && arr[i]!='u')
            {
                result+=arr[i];
            }
        }
        return result.toCharArray();
    }

    public static String removeOfVowels(String str)
    {
        String result="";
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)!='a' && str.charAt(i)!='e' && str.charAt(i)!='i' && str.charAt(i)!='o' && str.charAt(i)!='u')
            {
                result+=str.charAt(i);
            }
        }
        return result;
    }

    public static void main(String[] args) 
    {
        char[] arr={'h','e','l','l','o'};
        System.out.println(removeOfVowels(arr));

        String str="hello";
        System.out.println(removeOfVowels(str));
    }    
    
}
