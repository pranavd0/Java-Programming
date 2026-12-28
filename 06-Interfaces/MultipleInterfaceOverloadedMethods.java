/*
 * File Name        : MultipleInterfaceOverloadedMethods.java
 * Description      : Demonstrates implementing two interfaces declaring overloaded methods with different parameter lists.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Inside fun and Inside fun with no.
 * Algorithm        : Implement fun() from A and fun(int) from B in Demo.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

interface A
{
    void fun();
}

interface B
{
    void fun(int no);
}

class Demo implements A,B
{
    public void fun()
    {
        System.out.println("Inside fun");
    }
    public void fun(int no)
    {
        System.out.println("Inside fun with no");
    }
}

class MultipleInterfaceOverloadedMethods
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.fun();
        dobj.fun(11);
    }
}
