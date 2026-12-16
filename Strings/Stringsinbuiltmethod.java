package Strings;

public class Stringsinbuiltmethod 
{
    //toCharArray()
    //conv string into array
    // need: as string are immutable we need to conv to char array
    //syntax: char[] arr=str.toCharArray();

    public static void demotocararray()
    {
        String name="Algo";

        char[] arr=name.toCharArray();

        System.out.print(name);
        System.out.println();

        for (char c : arr) 
        {
            System.out.print(c+" ");
            
        }
    }

    //equals() -- compares two strings exact equality
    // actually equals compare the contents
    //Syntax : str1.equals(str2)
    // equals see even case sensitivity letter
    public static void demoequals()
    {
        String str1="Java";
        String str2="Java";
        String str3="java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
    }

    //equalsIgnoreCase() -- compares 2 strings but wont consider case sensitivity
    //upper case and lower case letters are treated as equal
    //syntax: str1.qualsIgnoreCase(str2)

    public static void demoequalsignorecase()
    {
        String str1="Java";
        String str2="Java";
        String str3="java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));

    }

    //compareTo -- compares string lexicographically
    //returns 0 -- if strings are equal
    //<0 -- if first string comes before second
    //>0 -- if first string comes after second
    // comparison is based on unicode values
    // syntax: str1.compareTo(str2)

    public static void democompareto()
    {
        String str1="Apple";
        String str2="Banana";
        String str3="Apple";
        String str4="App";

        System.out.println(str1.compareTo(str4));
        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo(str3));
        System.out.println(str2.compareTo(str1));

    }

    //compareToIgnoreCase()
    public static void democomparetoignorecase()
    {
        String str1="JAVA";
        String str2="java";
        String str3="Python";

        System.out.println(str1.compareToIgnoreCase(str2));
        System.out.println(str1.compareToIgnoreCase(str3));
        System.out.println();

    }

    //contains()
    public static void democontains()
    {
        String str1="JAVA Python c";

        System.out.println(str1.contains("Python"));

        System.out.println(str1.contains("Jagga"));

    }

    //trim()
    //remove leading spaces and trailling spaces only does not remove spaces between words
    //return type string
    //used: validation of user input,reading files etc
    public static void demotrim()
    {
        String str1="   JAVA   ";
        
        System.out.println(str1);
        System.out.println(str1.trim());

    }

    //split() -- breaks a string into pieces
    //return type: string[]
    //used: CSV File, sentence, names, Tokenization

    public static void demosplit()
    {
        String str1="JAVA Python C cpp";
        
        String[] words=str1.split(" ");

        for (String word : words) //result is array so we need loop
        {
            System.out.println(word);
        }
        System.out.println();

    }

    //substring(begin index) -- returns characters from begin index till end
    public static void demosubstring()
    {
        String str1="Programming";
        
        System.out.println(str1.substring(3));
        System.out.println();

    }

    //substring(begin index,end index) -- returns characters from begin index till end index what we given
    public static void demosubstringbeginennd()
    {
        String str1="Programming";
        
        System.out.println(str1.substring(3,7));
        System.out.println();

    }


    //indexof() -- returns first occurence if found, if not then returns -1
    // used: search, parsing, validation
    public static void demoindexof()
    {
        String str1="Programming";
        
        System.out.println(str1.indexOf('P'));
        System.out.println();

    }

    //other indexof methods --explore
    //lastindexof -- also explore



    //valueof()-- converts primitive data into string
    //overload method
    //int, double, float, long, boolean,char etc
    //used: Concatenation, display, File writing

    public static void demovalueof()
    {
        int number=100;
        String str= String.valueOf(number);
        System.out.println(str);
        System.out.println();

    }

    


    public static void main(String[] args)
    {
        demotocararray();

        System.out.println();
        System.out.println();
        demoequals();

        System.out.println();
        demoequalsignorecase();

        System.out.println();
        democompareto();

        System.out.println();
        democomparetoignorecase();

        System.out.println();
        democontains();

        System.out.println();
        demotrim();

        System.out.println();
        demosplit();

        System.out.println();
        demosubstring();

        System.out.println();
        demosubstringbeginennd();

        System.out.println();
        demoindexof();

        System.out.println();
        demovalueof();


    }
}
