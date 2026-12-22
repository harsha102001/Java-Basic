package StringDpp;

import java.util.ArrayList;

public class Initialincapital 
{
    public static ArrayList<Character> initialInCapital(char[] arr)
    {
        ArrayList<Character> list=new ArrayList<>();
        list.add(Character.toUpperCase(arr[0]));
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]==' ')
            {
                list.add(Character.toUpperCase(arr[i+1]));
            }
        }
        return list;
    }

    public static void main(String[] args) 
    {
        char[] arr= {'r','a','h','u','l',' ','d','r','a','v','i','d'};        
        System.out.println(initialInCapital(arr));

        String str="rahul dravid";
        System.out.println(initialInCapital(str.toCharArray()));
    }
    
}
