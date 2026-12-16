package DemoGenerics;

import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeueDemo 
{
    public static void demoArrayDeque()
    {
        ArrayDeque<Integer> mydata=new ArrayDeque<>();
        Queue<Integer> myQueue=new ArrayDeque<>();

        //stack
        mydata.push(1);
        mydata.push(2);
        System.out.println(mydata);
        System.out.println(mydata.pop());
        System.out.println(mydata);

        //Queue
        mydata.offer(2);
        mydata.offer(5);
        System.out.println(mydata);
        System.out.println(mydata.poll());
        System.out.println(mydata);

        //DEque or doubly ended queue
        mydata.addFirst(1);
        mydata.addFirst(2);
        System.out.println(mydata);
        System.out.println(mydata.removeFirst());

        mydata.addLast(2);
        mydata.addLast(3);
        System.out.println(mydata);
        System.out.println(mydata.removeLast());
        
    }
    public static void main(String[] args) 
    {
        demoArrayDeque();
        
    }
    
}
