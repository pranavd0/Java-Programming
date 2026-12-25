/*
 * File Name        : SingleLevelInheritance.java
 * Description      : Demonstrates single-level inheritance and constructor chaining from Base to Derived.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Base/Derived constructor messages followed by fun(), gun(), and sun() outputs.
 * Algorithm        : Extend Base in Derived, instantiate Derived, and invoke inherited and child methods.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Base
{
    public int i,j;

    public Base()
    {
        System.out.println("inside Base constructor");
    }

    public void fun()
    {
        System.out.println("inside Base fun");
    }

    public void gun()
    {
        System.out.println("inside Base gun");
    }
}

class Derived extends Base
{
    public int x,y;

    public Derived()
    {
        System.out.println("inside Derived contructor");
    }

    public void sun()
    {
        System.out.println("inside Derived sun");
    }
}

class SingleLevelInheritance 
{
    public static void main(String A[])
    {
        Derived dobj =new Derived();
        dobj.fun();
        dobj.gun();
        dobj.sun();
    }
}
