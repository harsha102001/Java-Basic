package DemoGenerics;

import java.util.HashMap;

public class AnagramBYusinghashmap 
{
    public static boolean isAnagram(String s1, String s2)
    {
        if (s1.length() != s2.length()) 
        {
            return false;
        }

        HashMap<Character,Integer> map=new HashMap<>();

        for (Character ch : s1.toCharArray()) 
        {
            if(map.containsKey(ch))
            {
                map.put(ch, map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }

        for (Character ch1 : s2.toCharArray()) 
        {
            if(map.containsKey(ch1))
            {
                map.put(ch1, map.get(ch1)-1);
            }
            else
            {
                return false;
            }
        }

        for (int values : map.values()) 
        {
            if(values!=0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) 
    {
        String s1 = "aabb";
        String s2 = "abba";

        if(isAnagram(s1, s2))
        {
            System.out.println("is anagram");
        }
        else
        {
            System.out.println("not anagram");
        }
        
    }
    
}
