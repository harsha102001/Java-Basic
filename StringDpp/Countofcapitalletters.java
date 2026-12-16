package StringDpp;

public class Countofcapitalletters 
{

    public static int getcountofcapitalletter(char[] ch)
    {
        int count=0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>'A'&&ch[i]<'Z')
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        char[] ch={'I','n','d','i','a','N','o','1'};
        int result= getcountofcapitalletter(ch);
        System.out.println(result);
    }
    
}
