package StringDpp;

public class Returinghowmanycharatsamepositionintoarr 
{
    public static int countOfSamePosition(char[] arr1,char[] arr2)
    {
        int count=0;
        for(int i=0;i<arr1.length && i<arr2.length;i++)
        {
            if(arr1[i]==arr2[i])
            {
                count++;
            }
        }
        return count;
    }

    public static int countOfSamePosition(String str1,String str2)
    {
        int count=0;
        for(int i=0;i<str1.length() && i<str2.length();i++)
        {
            if(str1.charAt(i)==str2.charAt(i))
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) 
    {
        char[] arr1={'h','e','l','l','o'};
        char[] arr2={'h','a','l','l','y'};
        System.out.println(countOfSamePosition(arr1,arr2));

        String str1="hello";
        String str2="hallo";
        System.out.println(countOfSamePosition(str1,str2));
    }
    
}
