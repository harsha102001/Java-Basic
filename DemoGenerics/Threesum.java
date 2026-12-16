package DemoGenerics;

import java.util.HashSet;

public class Threesum 
{
    public static boolean threeSum(int[] nums) 
    {

        for (int i = 0; i < nums.length; i++) 
        {

            HashSet<Integer> set = new HashSet<>();

            for (int j = i + 1; j < nums.length; j++) 
            {
                int rem = 0 - nums[i] - nums[j];

                if (set.contains(rem)) 
                {
                    return true;
                }

                set.add(nums[j]);
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int[] nums = {-1, 0,1,2, -1, -4};

        System.out.println(threeSum(nums));
    }


    
}
