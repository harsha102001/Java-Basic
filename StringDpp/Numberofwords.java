package StringDpp;

public class Numberofwords 
{
    public static int numberOfWords(char[] arr)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==' ')
            {
                count++;
            }
        }
        return count+1;
    }

    public static int numberOfWords(String str)
    {
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)==' ')
            {
                count++;
            }
        }
        return count+1;
    }
    
    public static void main(String[] args) 
    {
        char[] arr={'h','e','l','l','o',' ','w','o','r','l','d'};
        System.out.println(numberOfWords(arr));

        String str="hello world";
        System.out.println(numberOfWords(str));
    }
    
}
