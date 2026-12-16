package Strings;

public class StringBuilderbuffer 
{

    // 1 append() -- adds text to the end
    public static void dempappend()
    {
        StringBuilder sb =new StringBuilder("Java");

        sb.append(" Programming");

        System.out.println(sb);
    }

    // 2 insert()
    public static void dempInsert()
    {
        StringBuilder sb =new StringBuilder("Jva");

        sb.insert(1, 'a');

        System.out.println(sb);
    }

    // 3 delete()
    public static void dempdelete()
    {
        StringBuilder sb =new StringBuilder("Java Programming");

        sb.delete(4, 16);

        System.out.println(sb);
    }

    //4 replace()
    public static void dempreplace()
    {
        StringBuilder sb =new StringBuilder("Java");

        sb.replace(0, 4, "Python");

        System.out.println(sb);
    }

    //5 reverse()
    public static void dempreverse()
    {
        StringBuilder sb =new StringBuilder("Java");

        sb.reverse();

        System.out.println(sb);
    }

    //6 capacity()
    public static void democapacity()
    {
        StringBuilder sb =new StringBuilder("Java");

        System.out.println(sb.capacity());
    }

    //7 ensure capacity()
    public static void demoensurecapacity()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.ensureCapacity(0);

        System.out.println(sb);
    }

    //8 setcharat()
    public static void demosetcharat()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.setCharAt(0,'k');

        System.out.println(sb);
    }

    //9 setLength()
    public static void demosetlength()
    {
        StringBuilder sb = new StringBuilder("Programming");

        sb.setLength(7);;

        System.out.println(sb);// Program
    }

    //10  substring()  --explore and write code

    //11 tostring() -- explore and code


    //String Buffer -- same methods are available in StringBuffer too

    //1) Difference : Thread safe(Synchronized)
    public static void demostringbuffermethod()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");
        
        System.out.println(sb);

        sb.reverse();

        //implement other methods hear same as string buffer

        System.out.println(sb);
    }


    public static void main(String[] args)
    {
        dempappend();
        dempInsert();
        dempdelete();
        dempreplace();
        dempreverse();
        democapacity();
        demoensurecapacity();
        demosetcharat();
        demosetlength();

        demostringbuffermethod();
    }
    
}
