/*Return the array with every space replaced by an underscore '_'.
Input to the function:  ['h','i',' ','t','h','e','r','e']
Return from the function:  ['h','i','_','t','h','e','r','e']*/
package StringDpp;

public class Spacebyunderscore 
{
    public static char[] ispasswordright(char[] ch)
    {
        char[] newch=new char[ch.length];
        

        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]==' ')
            {
                newch[i]='_';
            }
            else
            {
                newch[i]=ch[i];
            }
        }
        return newch;

    }
    public static void main(String[] args) 
    {
        char[] ch={'h','i',' ','t','h','e','r','e'};
        char[]result=ispasswordright(ch);
        System.out.println(result);
        
    }
}
