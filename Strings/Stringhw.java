package Strings;

public class Stringhw 
{
    // Printing characters at even index in character array
    public static void evenindexchararray(char[] ch)
    {
        for(int i=0;i<ch.length;i++)
        {
            if(i%2==0)
            {
                System.out.print(ch[i]+" ");
            }
        }
    }

    // Printing character at even index in Strings
    public static void evenindexstring(String st)
    {
        for(int i=0;i<st.length();i++)
        {
            if(i%2==0)
            {
                System.out.print(st.charAt(i)+" ");
            }
        }
    }

    // Printing ascii values of character in chacter array
    public static void asciivaluesofcharinchararray(char[] ch)
    {
        for(int i=0;i<ch.length;i++)
        {
            System.out.print((int)ch[i]+" ");
        }
    }
    
    // Printing ascii values of character in String
    public static void asciivaluesofcharinString(String st)
    {
        for(int i=0;i<st.length();i++)
        {
            System.out.print((int)st.charAt(i)+" ");
        }
    }
    
    
    
    
    
    public static void main(String[] args)
    {
        char[] ch1={'j','a','v','a'};
        evenindexchararray(ch1);
        System.out.println();

        String st1="JAVA";
        evenindexstring(st1);
        System.out.println();

        char[] ch2={'H','a','r','s','h','a'};
        asciivaluesofcharinchararray(ch2);
        System.out.println();
        
        String st2="Harsha";
        asciivaluesofcharinString(st2);
        System.out.println();

        


    }
    
}
