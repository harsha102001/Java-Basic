package DemoGenerics;

public class MainDemogenericc 
{
    public static void main(String[] args) 
    {
        Box<Integer> intbox = new Box<Integer>(10);
        int value =intbox.get();
        System.out.println(value);


        Box<String> strbox = new Box<String>("Algorithm");
        String result=strbox.get();
        System.out.println(result);
        
    }
    
}
