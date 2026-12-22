package StringDpp;
import java.util.ArrayList;

public class Returingtheindexofgiveletter 
{
    public static ArrayList<Integer> indexOfGivenLetter(char[] arr,char ch)
    {
        ArrayList<Integer> indices = new ArrayList<>();

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==ch)
            {
                indices.add(i);
            }
        }
        return indices;
    }

    public static ArrayList<Integer> indexOfGivenLetter(String str,char ch)
    {
        ArrayList<Integer> indices = new ArrayList<>();

        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)==ch)
            {
                indices.add(i);
            }
        }
        return indices;
    }      

    public static void main(String[] args) 
    {
        char[] arr={'h','e','l','l','o'};
        System.out.println(indexOfGivenLetter(arr,'l'));

        String str="hello";
        System.out.println(indexOfGivenLetter(str,'o'));
    }
    
}
