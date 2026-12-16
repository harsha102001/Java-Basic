package DemoGenerics;

import java.util.ArrayList;

public class Ourownhash 
{
    public static String[] hash(ArrayList<String> name)
    {
        String[] hash=new String[10];

        for (String n :name ) 
        {
            int sum=0;
            for(int i=0;i<n.length();i++)
            {
                sum+=n.charAt(i);
            }

            hash[sum % hash.length]=n;
        }

        return hash;


    }

    public static void main(String[] args) 
    {
        ArrayList<String> names=new ArrayList<>();
        names.add("harsha");
        names.add("Punith");
        names.add("manoj");
        names.add("sachin");
        names.add("beeresh");

        String[] result=hash(names);

        for(int i=0;i<result.length;i++)
        {
            System.out.println(i +" ="+result[i]);
        }
        
    }
    
}
