/*
 * File Name        : MultipleInterfaceDistinctMethods.java
 * Description      : Demonstrates multiple inheritance of behavior by implementing two interfaces with distinct methods.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Inside fun and Inside gun.
 * Algorithm        : Implement both A (fun) and B (gun) interfaces in Demo.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

interface A
{
    void fun();
}

interface B
{
    void gun();
}

class Demo implements A,B
{
    public void fun()
    {
        System.out.println("Inside fun");
    }
    public void gun()
    {
        System.out.println("Inside gun");
    }
}

class MultipleInterfaceDistinctMethods
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.fun();
        dobj.gun();
    }
}
