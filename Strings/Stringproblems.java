
package Strings;

public class Stringproblems {

    // Counting vowels for char array
    public static void countvowels(char[] ch) 
    {
        int count = 0;

        for (int i = 0; i < ch.length; i++) 
        {
            if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i'|| ch[i] == 'o' || ch[i] == 'u'
                || ch[i] == 'A' || ch[i] == 'E'|| ch[i] == 'I' || ch[i] == 'O'|| ch[i] == 'U') 
            {
                count++;
            }
        }
        System.out.println(count);
    }

    // Counting vowels for String
    public static void countvowelsforstring(String st) 
    {
        int count = 0;

        for (int i = 0; i < st.length(); i++) 
        {
            if (st.charAt(i) == 'a' || st.charAt(i) == 'e'|| st.charAt(i) == 'i' || st.charAt(i) == 'o'
                || st.charAt(i) == 'u' || st.charAt(i) == 'A'|| st.charAt(i) == 'E' || st.charAt(i) == 'I'
                || st.charAt(i) == 'O' || st.charAt(i) == 'U') 
            {
                count++;
            }
        }
        System.out.println(count);
    }

    //Counting upper case letter in char array
    public static void uppercaseincharaaray(char[] ch)
    {
        int count=0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>='A' && ch[i]<='Z')
            {
                count++;
            }
        }
        System.out.println(count);
    }

    //Counting upper case letter in String
    public static void uppercaseinstring(String st) 
    {
        int count = 0;

        for (int i = 0; i < st.length(); i++) {
            if (st.charAt(i)>='A'&& st.charAt(i)<='Z') 
            {
                count++;
            }
        }
        System.out.println(count);
    }

    // count digits in a char array
    public static void countdigitinchararray(char[] ch)
    {
        int count=0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>='0' && ch[i]<='9')
            {
                count++;
            }
        }
        System.out.println("Number of Digits in char array is:  "+count);
    }

    // count digits in a given string
    public static void countdigitinstring(String st)
    {
        int count=0;

        for (int i = 0; i < st.length(); i++) {
            if (st.charAt(i)>='0'&& st.charAt(i)<='9') 
            {
                count++;
            }
        }
        System.out.println("Number of Digits in String is: "+count);

    }

    // count special characters in char array
    public static void countspclcharinchararray(char[] ch)
    {
        int count=0;
        for(int i=0;i<ch.length;i++)
        {
            if (!((ch[i]>='A'&&ch[i]<='Z')||
            (ch[i]>='0'&&ch[i]<='9')||
            (ch[i]>='a'&&ch[i]<='z')))
            {
                count++;
            }
        }
        System.out.println("Number of spcl charcter in char array is:  "+count);
    }

    //count special characters in string

    public static void countspclcharinstring(String st)
    {
        int count=0;

        for (int i = 0; i < st.length(); i++) 
        {
            if (!((st.charAt(i)>='A'&&st.charAt(i)<='Z')||
            (st.charAt(i)>='0'&&st.charAt(i)<='9')||
            (st.charAt(i)>='a'&&st.charAt(i)<='z')))
            {
                count++;
            }
        }
        System.out.println("Number of Special character in String is: "+count);

    }

    //Search for 'o' in char array

    public static void searchforoinchararray(char[] ch)
    {
        boolean flag=false;
        for(int i=0;i<ch.length;i++)
        {
            if (ch[i]=='o')
            {
                flag=true;
                break;
            }
        }
        if(flag)
        {
            System.out.println("yes 'o' was there in giving char array");
    
        }
        else
        {
            System.out.println("No 'o' not present");
        }
        
    }

    //Search for 'o' in string

    public static void searchforoinstring(String st)
    {
        
        boolean flag=false;
        for(int i=0;i<st.length();i++)
        {
            if (st.charAt(i)=='o')
            {
                flag=true;
                break;
            }
        }
        if(flag)
        {
            System.out.println("yes 'o' was there in giving string");
    
        }
        else
        {
            System.out.println("No 'o' not present");
        }

    }

    //count occurence
    public static void countoccuranceinchararray(char[] ch)
    {
        int count=0;
        int key='o';

        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]==key)
            {
                count++;
            }
        }
        System.out.println((char)(key)+" occurance is: "+count);
    }


    public static void main(String[] args) {

        char[] ch = {'H', 'A', 'R', 'S', 'H', 'A'};
        countvowels(ch);

        String st1 = "HARSHA";
        countvowelsforstring(st1);

        uppercaseincharaaray(ch);

        uppercaseinstring(st1);

        char[] ch2={'H', '1', 'R', '0', 'H', '4'};
        countdigitinchararray(ch2);

        String st2="H1A5";
        countdigitinstring(st2);

        char[] ch3={'H', '@', 'R', '@', 'H', '4'};
        countspclcharinchararray(ch3);;

        String st3="H@r@$s";
        countspclcharinstring(st3);

        char[] ch4={'H', 'o', 'R', '@', 'H', '4'};
        searchforoinchararray(ch4);

        String st4="Hor@$s";
        searchforoinstring(st4);

        char[] ch5={'H', 'o', 'R', '@', 'H', '4'};
        countoccuranceinchararray(ch5);
    }
}
