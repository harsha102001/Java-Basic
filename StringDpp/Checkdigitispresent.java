package StringDpp;

public class Checkdigitispresent 
{
    public static boolean isdigitpresent(char[] ch)
    {
        boolean flag=false;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i] >= '0' && ch[i] <= '9')
            {
                flag=true;
            }
        }
        if(flag)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String[] args) 
    {
        char[] ch={'p','a','s','s','1'};
        boolean result=isdigitpresent(ch);
        System.out.println(result);
    }
    
}
