package StringDpp;

public class CountofgradeA 
{
    public static int countOfGradeA(char[] arr)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]=='A')
            {
                count++;
            }
        }
        return count;
    }

    public static int countOfGradeA(String str)
    {
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='A')
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) 
    {
        char[] arr={'A','B','A','C','A','B'};
        System.out.println(countOfGradeA(arr));

        String str="ABCDEFGHIJ";
        System.out.println(countOfGradeA(str));
    }
    
}
