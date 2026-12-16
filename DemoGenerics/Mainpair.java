package DemoGenerics;

public class Mainpair 
{
    public static void main(String[] args) 
    {
        Pair<Integer,String> pair=new Pair<Integer,String>(1,"harsha");
        System.out.println(pair.getKey());
        System.out.println(pair.getvalue());
        
    }
    
}
