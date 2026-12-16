package StringDpp;

import java.util.Scanner;

public class Countofgivencharacter 
{
    public static int getCountofGivenChar(char[] arr,char ch)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==ch)
            {
                count++;
            }
        }

        return count;
    }
    
    public static int getCountofGivenCharString(String s,char ch)
    {
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==ch)
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        char ch;
        System.out.println("enter a character to find a count of it: ");
        ch=sc.next().charAt(0);

        char[] arr={'a','p','p','l','e'};
        int result=getCountofGivenChar(arr,ch);
        String s="Apple";

        System.out.println(result);

        int stringresult=getCountofGivenCharString(s,ch);

        System.out.println(stringresult);

        sc.close();
    }
}
