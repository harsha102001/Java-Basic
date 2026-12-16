package DemoGenerics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Twosumusinghashmap 
{
    public static int[] twosum(int[] nums, int target)
    {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            int rem=target-nums[i];

            if(map.containsKey(rem))
            {
                return new int[]{map.get(rem),i};
            }
            map.put(nums[i], i);
        }

        return new int[]{-1,-1};
    }

    public static int[] twosumhashset(int[] nums, int target)
    {
        HashSet<Integer> map=new HashSet<>();

        for(int i=0;i<nums.length;i++)
        {
            int rem=target-nums[i];

            if(map.contains(rem))
            {
                return new int[]{rem,nums[i]};
            }
            map.add(nums[i]);
        }

        return new int[]{-1,-1};
    }
    public static void main(String[] args) 
    {
        int[] arr = {2, 7, 11, 15};

        int[] result = twosumhashset(arr, 9);

        System.out.println(Arrays.toString(result));
    }
    
}
