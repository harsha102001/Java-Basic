package Strings;

public class Regxmetaandquantifiers 
{
    //1 \d -- Matches one digit
    public static void checkdigit()
    {
        String str="8";

        System.out.println(str.matches("\\d"));// extra var alli store aagide --true
        System.out.println("A".matches("\\d"));//directly--false
        System.out.println();
    }

    //2 \w -- matches one word character
    // equal to -- a-z, 0-9, A-Z

    public static void checkword()
    {
        System.out.println("A".matches("\\w"));//true
        System.out.println("9".matches("\\w"));//true
        System.out.println("@".matches("\\w"));//false
        System.out.println("_".matches("\\w"));//true
        System.out.println(" ".matches("\\w"));//false
        System.out.println();
    }

    //3 \D -- matches anything except digits
    public static void checknondigit()
    {
        System.out.println("A".matches("\\D"));//true
        System.out.println("5".matches("\\D"));//false
        System.out.println(" ".matches("\\D"));//true
        System.out.println();
    }

    //4 \s -- Matches one white space
    public static void checkspace()
    {
        System.out.println(" ".matches("\\s"));//true
        System.out.println("A".matches("\\s"));//false
        System.out.println("@".matches("\\s"));//false
        System.out.println();
    }

    //5 \S -- matches any non white space
    public static void checknonspace()
    {
        System.out.println("A".matches("\\S"));//true
        System.out.println(" ".matches("\\S"));//false
        System.out.println("".matches("\\S"));//false
        System.out.println();
    }

    //6 \W -- matches spacial chars(non word chars)
    public static void checknonword()
    {
        System.out.println("@".matches("\\W"));//true
        System.out.println("#".matches("\\W"));//true
        System.out.println("A".matches("\\W"));//false
        System.out.println();
    }


    // Quantifier Method
    //1) star operator
    public static void startquant()
    {
        String s1 ="abcbbaaac";
        String s2="";
        String s3="abc7";

        System.out.println(s1.matches("[abc]*"));//true
        System.out.println(s2.matches("[abc]*"));//true
        System.out.println(s3.matches("[abc]*"));//false
        System.out.println();
    }

    //2) plus operator
    public static void plusquant()
    {
        String s1 ="abc";
        String s2="";
        String s3="aaabbb";

        System.out.println(s1.matches("[abc]+"));//true
        System.out.println(s2.matches("[abc]+"));//false
        System.out.println(s3.matches("[abc]+"));//true
        System.out.println();
    }

    //3) exact count-{count}
    public static void exactcountquant()
    {
        String s1 ="abc";
        String s2="ab";
        String s3="abcd";

        System.out.println(s1.matches("[abc]{3}"));//true
        System.out.println(s2.matches("[abc]{3}"));//false
        System.out.println(s3.matches("[abc]{3}"));//false
        System.out.println();
    }

    //4){min,max} 
    public static void minmaxquant()
    {
        String s1 ="abccba";
        String s2="ab";
        String s3="abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));//true
        System.out.println(s2.matches("[abc]{3,7}"));//false
        System.out.println(s3.matches("[abc]{3,7}"));//false
        System.out.println();
    }

    //5)? -- 0 or 1 
    public static void qstnmarkquant()
    {
        String s1 ="ac";
        String s2="abc";
        String s3="abbc";

        System.out.println(s1.matches("ab?c"));//true
        System.out.println(s2.matches("ab?c"));//true
        System.out.println(s3.matches("ab?c"));//false
        System.out.println();
    }
    public static void main(String[] args)
    {
        checkdigit();
        checkword();
        checknondigit();
        checkspace();
        checknonspace();
        checknonword();
        startquant();
        plusquant();
        exactcountquant();
        minmaxquant();
        qstnmarkquant();
    }
    
}
