package StringDpp;

public class Votecount 
{
    public static char voteCount(char[] arr1,char[] arr2,char[] arr3)
    {
        int countA=0;
        int countB=0;
        for(int i=0;i<arr1.length;i++)
        {
            if(arr1[i]=='A')
            {
                countA++;
            }
            else if(arr1[i]=='B')
            {
                countB++;
            }
        }
        return countA>countB?'A':'B';
    }


    public static void main(String[] args) 
    {
        char[] arr1={'A','B','A','B','A'};
        char[] arr2={'B','A','B','A','B'};
        char[] arr3={'A','B','A','B','A'};
        System.out.println(voteCount(arr1,arr2,arr3));

    }
    
}
