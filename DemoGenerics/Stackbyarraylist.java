package DemoGenerics;

import java.util.ArrayList;

public class Stackbyarraylist 
{
    int size;
    ArrayList<Integer> stack;

    Stackbyarraylist(int size)
    {
        this.size=size;
        this.stack=new ArrayList<>(size);
    }


    void push(int value)
    {
        if(this.stack.size()==this.size)
        {
            System.out.println("stack is full");
            return;
        }
        stack.addLast(value);
    }
    int pop()
    {
        if(this.stack.size()==0)
        {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack.removeLast();
    }

    int peek()
    {
        if(this.stack.size()==0)
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return stack.getLast();
    }

    void display()
    {
        if(this.stack.size()==0)
        {
            System.out.println("stack is empty");
            return ;
        }
        System.out.println(stack);
    }


    public static void main(String[] args) 
    {
        Stackbyarraylist obj = new Stackbyarraylist(5);

        obj.display();

        obj.push(10);
        obj.push(20);
        obj.push(30);
        obj.push(40);
        obj.push(50);
        obj.display();

        System.out.println(obj.pop());
        
        
        obj.display();

        System.out.println(obj.peek());
        


        
        
    }
}
