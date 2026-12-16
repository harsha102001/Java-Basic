package Strings;

public class Stringproblems2 
{

    //finding largest element in char array
    public static void largestchar()
    {
        char[] name={'J','A','V','A'};

        char largest=name[0];

        for(int i=1;i<name.length;i++)
        {
            if(name[i]>largest)
            {
                largest=name[i];
            }
        }

        System.out.println(largest);
    }

    //reversing char array
    public static void revchararray()
    {
        char[] name={'J','A','V','A'};

        int l=0;
        int r=name.length-1;
        while(l<r)
        {
            char temp=name[l];
            name[l]=name[r];
            name[r]=temp;

            l++;
            r--;
        }

        System.out.println(name);
    }

    //rev string
    public static void revstring()
    {
        String name="JAVA";


        String ans="";

        for(int i=name.length()-1;i>=0;i--)
        {
            ans=ans+name.charAt(i);
        }
        System.out.println(ans);
    }

    public static void main(String[] args)
    {
        largestchar();
        revchararray();
        revstring();
    }
    
}
