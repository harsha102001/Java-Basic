package StringDpp;

public class Anagram 
{
    public static boolean isAnagram(char[] arr1,char[] arr2)
    {
        if(arr1.length!=arr2.length)
        {
            return false;
        }
        int[] count=new int[256];
        for(int i=0;i<arr1.length;i++)
        {
            count[arr1[i]]++;
            count[arr2[i]]--;
        }
        for(int i=0;i<256;i++)
        {
            if(count[i]!=0)
            {
                return false;
            }
        }
        return true;
    }

    public static boolean isAnagram(String str1,String str2)
    {
        if(str1.length()!=str2.length())
        {
            return false;
        }
        int[] count=new int[256];
        for(int i=0;i<str1.length();i++)
        {
            count[str1.charAt(i)]++;
            count[str2.charAt(i)]--;
        }
        for(int i=0;i<256;i++)
        {
            if(count[i]!=0)
            {
                return false;
            }
        }
        return true;
    }

    

    public static void main(String[] args) 
    {
        char[] arr1={'h','e','l','l','o'};
        char[] arr2={'o','l','l','e','h'};
        System.out.println(isAnagram(arr1,arr2));

        String str1="hello";
        String str2="olleh";
        System.out.println(isAnagram(str1,str2));
    }
    
}
