/*
 * File Name        : EncapsulationDemo.java
 * Description      : Demonstrates basic encapsulation by bundling fields and a method inside a class.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Prints "inside fun" followed by default field values 0 and 0.
 * Algorithm        : Instantiate Marvellous object, invoke fun(), and access public fields.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Marvellous
{
    public int no1;
    public int no2;

    public void fun()
    {
        System.out.println("inside fun");
    }
}
class EncapsulationDemo
{
    public static void main(String A[]) 
    {
        Marvellous mobj = new Marvellous();
        mobj.fun();
        System.out.println(mobj.no1); 
        System.out.println(mobj.no2);    
    } 
}
