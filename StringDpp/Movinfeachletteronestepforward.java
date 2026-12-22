package StringDpp;

public class Movinfeachletteronestepforward 
{
    public static char[] moveInEachLetterOneStepForward(char[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]=='z')
            {
                arr[i]='a';
            }
            else if(arr[i]=='Z')
            {
                arr[i]='A';
            }
            else
            {
                arr[i]++;
            }
        }
        return arr;
    }

    public static String moveInEachLetterOneStepForward(String str)
    {
        String result="";
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='z')
            {
                result+='a';
            }
            else if(ch=='Z')
            {
                result+='A';
            }
            else
            {
                result+=(char)(ch+1);
            }
        }
        return result;
    }

    public static void main(String[] args) 
    {
        char[] arr={'a','b','c','d','z'};
        System.out.println(moveInEachLetterOneStepForward(arr));

        String str="hello";
        System.out.println(moveInEachLetterOneStepForward(str));
    }
    
}
