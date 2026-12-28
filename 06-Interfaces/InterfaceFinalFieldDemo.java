/*
 * File Name        : InterfaceFinalFieldDemo.java
 * Description      : Demonstrates that interface fields are implicitly public, static, and final (cannot be modified).
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : 11
 * Algorithm        : Access interface constant Demo.no directly; commented increment illustrates finality rule.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

interface Demo
{
    int no = 11;    // public static final
    void fun();     // public abstract
}

class Hello implements Demo
{
    public void fun()
    {}
}

class InterfaceFinalFieldDemo
{
    public static void main(String A[])
    {
        System.out.println(Demo.no);
        // Demo.no++;  // Demo.no = Demo.no + 1;
        // i++; -> i = i + 1;
    }
}
