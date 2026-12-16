/*Password check: return true if the password has at least 8 characters and at least one digit.
Input to the function:  ['s','e','c','r','e','t','9','x']
Return from the function:  true*/
package StringDpp;

public class Passwoedcheck 
{
    public static boolean ispasswordright(char[] ch)
    {
        boolean flag=false;

        if(ch.length<8)
        {
            return false;
        }

        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>='0' &&ch[i]<='9')
            {
                flag=true;
                break;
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
        char[] ch={'s','e','c','r','e','t','9','x'};
        boolean result=ispasswordright(ch);
        System.out.println(result);
        
    }

    
}
