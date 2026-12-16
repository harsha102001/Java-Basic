package DemoGenerics;

import java.util.ArrayList;
import java.util.HashMap;

public class Findduplicates 
{
    public static ArrayList<Integer> finddup(int[] nums)
    {
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<nums.length;i++)
        {
            if(map.containsKey(nums[i]))
            {
                map.put(nums[i],map.get(nums[i])+1);
            }

            else
            {
                map.put(nums[i], 1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int value : map.keySet()) 
        {
            if(map.get(value)>1)
            {
                result.add(value);
            }
            
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,1,2};
        ArrayList<Integer> re=finddup(arr);
        System.out.println(re);
        
    }
    
}
