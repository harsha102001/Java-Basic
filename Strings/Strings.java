package Strings;

public class Strings 
{
    //1 take character as I/P print this char as it is and print its Ascii value

    public static void demo1(char ch)
    {
        System.out.println(ch);
        System.out.println((int)(ch));
        System.out.println();
    }

    //2 Assign a ascii value to a character

    public static void demo2(char ch)
    {
        System.out.println(ch);
        System.out.println();
    }

    //3 printing current character and next character
    public static void demo3(char ch)
    {
        System.out.println(ch);
        System.out.println((char)(ch+1));
        System.out.println();
    }

    //4 take 'B' comeback to 'A' 

    public static void demo4(char ch)
    {
        System.out.println(ch);
        System.out.println((char)(ch-1));
        System.out.println();
    }

    //5 upper to lower 

    public static void demo5(char ch)
    {
        System.out.println((char)(ch+32));
        System.out.println();
    }

    //6 lower to upper  

    public static void demo6(char ch)
    {
        System.out.println((char)(ch-32));
        System.out.println();
    }

    //problem on character array
    // 1 create a char array of size 5 dont initialize;

    public static void chararraydemo1(char[] ch)
    {
        for(int i=0;i<ch.length;i++)
        {
            System.out.print((int)(ch[i])+" ");
        }
        System.out.println();
        
    }

    // 2 create a char array and intialize  ABCDE print using loop;

    public static void chararraydemo2(char[] ch)
    {
        for(int i=0;i<ch.length;i++)
        {
            System.out.print(ch[i]+" ");
        }
        System.out.println();
        System.out.println(ch);
        
    }

    // 3 create a char array and print length;

    public static void chararraydemo3(char[] ch)
    {
        System.out.println();
        System.out.println(ch.length);
        
    }

    // 4 demo of ascii values stored chars;

    public static void chararraydemo4(char[] ch)
    {
        System.out.println();
        for(int i=0;i<ch.length;i++)
        {
            System.out.print(ch[i]+" ");
        }
        System.out.println();
        
    }

    // 5 partial initialization;

    public static void chararraydemo5(char[] ch)
    {
        System.out.println();

        ch[0]='A';
        ch[1]='B';
        for(int i=0;i<ch.length;i++)
        {
            System.out.print(ch[i]+" ");
        }
        System.out.println();
        
    }

    //string 

    //1 create a string and print and find length

    public static void stringdemo1(String st)
    {
        System.out.println();
        System.out.println(st);
        System.out.println(st.length());
        
    }

    public static void main(String[] args)
    {
        
        char ch1='A';
        demo1(ch1);

        char ch2=65;
        demo2(ch2);

        char  ch3='A';
        demo3(ch3);

        char ch4='B';
        demo4(ch4);

        char ch5='A';
        demo5(ch5);

        char ch6='a';
        demo6(ch6);

        char[] ca1=new char[5];
        chararraydemo1(ca1);

        char[] ca2={'A','B','C','D','E'};
        chararraydemo2(ca2);

        char[] ca3={'A','B','C','D','E'};
        chararraydemo3(ca3);

        char[] ca4={65,66,67,68,69};
        chararraydemo4(ca4);

        char[] ca5=new char[5];
        chararraydemo5(ca5);

        String s1="java";
        stringdemo1(s1);  

    }
    
}
