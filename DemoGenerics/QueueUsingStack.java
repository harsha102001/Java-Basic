package DemoGenerics;

import java.util.ArrayDeque;

public class QueueUsingStack 
{
    ArrayDeque<Integer> inputstack = new ArrayDeque<>();
    ArrayDeque<Integer> outputstack = new ArrayDeque<>();

    public void enque(int data)
    {
        inputstack.push(data);
    }

    public int dequeue()
    {
        if(inputstack.isEmpty() && outputstack.isEmpty())
        {
            return -1;
        }

        if(!outputstack.isEmpty())
        {
            return outputstack.pop();
        }
        
        while (!inputstack.isEmpty()) 
        {
            outputstack.push(inputstack.pop());
        }
        return outputstack.pop();
    }

    public int peek()
    {
        if(inputstack.isEmpty() && outputstack.isEmpty())
        {
            return -1;
        }

        if(!outputstack.isEmpty())
        {
            return outputstack.peek();
        }
        
        while (!inputstack.isEmpty()) 
        {
            outputstack.push(inputstack.pop());
        }
        return outputstack.peek();
    }

    public static void main(String[] args) 
    {
        QueueUsingStack obj = new QueueUsingStack();
        obj.enque(10);

        
        
    }
    
}