package Strings;

public class Decodecompressedstring 
{
    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder();

        for(int i=0;i<input.length(); i=i+2)
        {
            char currentchar=input.charAt(i);
            int currnum=input.charAt(i+1)-'0'; // parsing -- cov one format to another

            for(int j=1;j<=currnum;j++)
            {
                answer.append(currentchar);
            }
        }
        return answer.toString();
    }
    public static void testdecode(String a)
    {
        for(int i=0;i<a.length();i++)
        {
            System.out.println("input: "+a);
            System.out.println("result: "+decode(a));
        }

    }
    public static void main(String[] args)
    {
        testdecode("a3b4c2");
        testdecode("x1y5");
        testdecode("m2n3");

    }
    
}
