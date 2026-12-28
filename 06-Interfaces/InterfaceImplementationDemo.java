/*
 * File Name        : InterfaceImplementationDemo.java
 * Description      : Demonstrates defining an interface and implementing its contract along with an extra concrete method.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : 21, 1, and 110.
 * Algorithm        : Implement Calculations interface in Mathematics class and call arithmetic methods.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

interface Calculations
{
    int addition(int no1,int no2);
    int subtraction(int no1,int no2);
}

class Mathematics implements Calculations
{
    public int addition(int no1,int no2)
    {
        return no1+no2;
    }
    public int subtraction(int no1,int no2)
    {
        return no1-no2;
    }
    int Multiplication(int no1,int no2)
    {
        return no1*no2;
    }
}

public class InterfaceImplementationDemo {
    public static void main(String[] args) {
        Mathematics mobj=new Mathematics();
        System.out.println(mobj.addition(11,10));
        System.out.println(mobj.subtraction(11,10));
        System.out.println(mobj.Multiplication(11,10));
    }
}
