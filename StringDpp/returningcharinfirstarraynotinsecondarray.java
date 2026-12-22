package StringDpp;

public class returningcharinfirstarraynotinsecondarray 
{
    public static char[] returningCharInFirstArrayNotInSecondArray(char[] arr1,char[] arr2)
    {
        String result="";
        for(int i=0;i<arr1.length;i++)
        {
            boolean found=false;
            for(int j=0;j<arr2.length;j++)
            {
                if(arr1[i]==arr2[j])
                {
                    found=true;
                    break;
                }
            }
            if(!found)
            {
                result+=arr1[i];
            }
        }
        return result.toCharArray();
    }

    public static String returningCharInFirstArrayNotInSecondArray(String str1,String str2)
    {
        String result="";
        for(int i=0;i<str1.length();i++)
        {
            boolean found=false;
            for(int j=0;j<str2.length();j++)
            {
                if(str1.charAt(i)==str2.charAt(j))
                {
                    found=true;
                    break;
                }
            }
            if(!found)
            {
                result+=str1.charAt(i);
            }
        }
        return result;
    }

    public static void main(String[] args) 
    {
        char[] arr1={'h','e','l','l','o'};
        char[] arr2={'h','e','y'};
        System.out.println(returningCharInFirstArrayNotInSecondArray(arr1,arr2));

        String str1="hello";
        String str2="hey";
        System.out.println(returningCharInFirstArrayNotInSecondArray(str1,str2));
    }
    
}
