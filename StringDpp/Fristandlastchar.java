package StringDpp;

public class Fristandlastchar 
{
    public static char[] getfirstandlastchar(char[] arr)
    {
        char[] ch=new char[2];

        ch[0]=arr[0];
        ch[1]=arr[arr.length-1];
        return ch;
    }

    public static void main(String[] args) 
    {
        char[] ch={'m','a','n','g','o'};
        char[] result= getfirstandlastchar(ch);
        System.out.println(result);
    }
    
}
