package Strings;

public class Regularexpresion 
{
    public static void main(String[] args)
    {
        String str="a";
        
        System.out.println(str.matches(".")); //true

        
        System.out.println(str.matches("[abc]")); //true

        System.out.println(str.matches("[abc][vz]"));//false

        System.out.println(str.matches("[^abc]"));//false

        System.out.println(str.matches("[a-z1-7]"));//true

        System.out.println(str.matches("[A|B]"));//false

        System.out.println(str.matches("XZ"));//false
        System.out.println();
    }
    
}
