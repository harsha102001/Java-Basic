package DemoGenerics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Mutualfriends 
{
    public static ArrayList<String> getmutualfriend(ArrayList<String> friendslist1, ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends=new ArrayList<String>();

        for(int i=0;i<friendslist1.size();i++)
        {
            String name1=friendslist1.get(i);
            for(int j=0;j<friendslist2.size();j++)
            {
                String name2=friendslist2.get(j);
                if(name1.equalsIgnoreCase(name2))
                {
                    mutualfriends.add(name1);
                }
            }

        }
        return mutualfriends;
    }

    public static ArrayList<String> getmutualfriendV2(ArrayList<String> friendslist1, ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends=new ArrayList<String>();

        for (String name1 : friendslist1) 
        {
            for (String name2 : friendslist2) 
            {
                if(name1.equalsIgnoreCase(name2))
                {
                    mutualfriends.add(name1);
                }
            }

        }
        return mutualfriends;
    }

    public static ArrayList<String> getmutualfriendfast(ArrayList<String> friendslist1, ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends=new ArrayList<String>();
        HashSet<String> list1set=new HashSet<String>();

        for (String name1 : friendslist1) 
        {
            list1set.add(name1.toLowerCase());   
        }

        for (String name2: friendslist2) 
        {
            if(list1set.contains(name2.toLowerCase()))
            {
                mutualfriends.add(name2);
            }
            
        }
        return mutualfriends;
    }

    public static ArrayList<String> getmutualfriendsuperfast(ArrayList<String> friendslist1, ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends=new ArrayList<String>();
        HashMap<String,Integer> list1Map=new HashMap<String,Integer>();

        for (String name1 : friendslist1) 
        {
            list1Map.put(name1.toLowerCase(),1);   
        }

        for (String name2: friendslist2) 
        {
            if(list1Map.containsKey(name2.toLowerCase()))
            {
                mutualfriends.add(name2);
            }
            
        }
        return mutualfriends;
    }

    public static void main(String[] args) 
    {
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();

        list1.add("harsha");
        list1.add("bhargav");
        list1.add("punith");
        list1.add("chethan");
        list1.add("beeresh");
        list1.add("divya");
        System.out.println(list1);

        list2.add("harsha");
        list2.add("ganesh");
        list2.add("rajesh");
        list2.add("sharath");
        list2.add("sidharth");
        list2.add("divya");
        System.out.println(list2);

        ArrayList<String> mutualfriends = getmutualfriend(list1, list2);
        System.out.println(mutualfriends);

        ArrayList<String> mutualfriendsv2 = getmutualfriendV2(list1, list2);
        System.out.println(mutualfriendsv2);

        ArrayList<String> mutualfriendsfast = getmutualfriendfast(list1, list2);
        System.out.println(mutualfriendsfast);

        ArrayList<String> mutualfriendssuperfast = getmutualfriendsuperfast(list1, list2);
        System.out.println(mutualfriendssuperfast);
    }
    
}
