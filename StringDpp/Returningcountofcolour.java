package StringDpp;

public class Returningcountofcolour 
{
    public static int[] countOfColour(char[] arr)
    {
        int countred=0;
        int countgreen=0;
        int countyellow=0;
        int[] count=new int[3];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]=='R' || arr[i]=='r')
            {
                countred++;
            }
            else if(arr[i]=='G' || arr[i]=='g')
            {
                countgreen++;
            }
            else if(arr[i]=='Y' || arr[i]=='y')
            {
                countyellow++;
            }
        }
        count[0]=countred;
        count[1]=countgreen;
        count[2]=countyellow;
        return count;
    }

    public static int[] countOfColour(String str)
    {
        int countred=0;
        int countgreen=0;
        int countyellow=0;
        int[] count=new int[3];
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='R' || str.charAt(i)=='r')
            {
                countred++;
            }
            else if(str.charAt(i)=='G' || str.charAt(i)=='g')
            {
                countgreen++;
            }
            else if(str.charAt(i)=='Y' || str.charAt(i)=='y')
            {
                countyellow++;
            }
        }
        count[0]=countred;
        count[1]=countgreen;
        count[2]=countyellow;
        return count;
    }

    public static void main(String[] args) 
    {
        char[] arr={'R','G','B','R','G','R'};
        System.out.println(countOfColour(arr));
        for(int i=0;i<countOfColour(arr).length;i++)
        {
            System.out.print(countOfColour(arr)[i]+" ");
        }

        String str="RGBRGBR";
        System.out.println(countOfColour(str));
        for(int i=0;i<countOfColour(str).length;i++)
        {
            System.out.print(countOfColour(str)[i]+" ");
        }
    }
    
}
