package DemoGenerics;

import java.util.*;

public class ArrayListproblem1 
{ 
    public static void main(String[] args) 
    {
        ArrayList<String> obj=new ArrayList<>();
        obj.add("sachin");
        obj.add("harsha");
        obj.add("shreyas");
        obj.addFirst("millan");
        obj.addLast("hemanth");
        for(int i=0;i<obj.size();i++)
        {
            String name=obj.get(i);
            System.out.println(name + " " + name.length());
        }

        obj.removeFirst();
        obj.removeLast();

        System.out.println("After remove action");
        for(int i=0;i<obj.size();i++)
        {
            String name=obj.get(i);
            System.out.println(name + " " + name.length());
        }

        if(obj.contains("harsha"));
        {
            System.out.println("is there");
        }


        
    }
    
}
