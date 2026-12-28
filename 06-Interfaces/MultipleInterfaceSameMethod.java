/*
 * File Name        : MultipleInterfaceSameMethod.java
 * Description      : Demonstrates a class implementing two interfaces that declare an identical method signature.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Inside fun
 * Algorithm        : Implement both A and B interfaces in Demo with a single fun() implementation.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

interface A
{
    void fun();         
}

interface B
{
    void fun();    
}

class Demo implements A,B
{
    public void fun()
    {
        System.out.println("inside demo fun");
    }
}

public class MultipleInterfaceSameMethod 
{
    public static void main(String[] args) 
    {
        Demo dobj =new Demo();
        dobj.fun();
    }
}
