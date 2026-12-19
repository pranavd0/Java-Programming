/*
 * File Name        : ObjectToStringFormatted.java
 * Description      : Demonstrates overriding Object.toString() to format instance field values.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Value of i : 11 Value of j : 21 and Value of i : 51 Value of j : 101.
 * Algorithm        : Override toString() returning formatted i and j values.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Marvellous
{
    public int i,j;
    
    public Marvellous(int a, int b)
    {
        this.i=a;
        this.j=b;
    }

    public String toString()
    {
        return "Value of i : "+this.i+" Value of j : "+this.j;
    }
}

class ObjectToStringFormatted 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(51, 101);

        System.out.println(mobj1);      //whenever we tries to print object java internally calls the toString method inside Object class
        System.out.println(mobj2);
    }
}
