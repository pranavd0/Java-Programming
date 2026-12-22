/*
 * File Name        : DefaultAndParameterizedConstructor.java
 * Description      : Demonstrates constructor overloading with default and parameterized constructors.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Messages from both default and parameterized constructors.
 * Algorithm        : Instantiate Demo using no-arg and two-arg constructors.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Demo
{
    public Demo()
    {
        System.out.println("inside default constructor");
    }

    public Demo(int i, int j)
    {
        System.out.println("inside paramaterised constructor");
    }
}



public class DefaultAndParameterizedConstructor
{
    public static void main(String A[])
    {
        Demo dobj1=new Demo();
        Demo dobj2=new Demo(11,21);
        
    }
}
