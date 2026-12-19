/*
 * File Name        : ObjectToStringOverride.java
 * Description      : Demonstrates overriding Object.toString() to return a custom string message.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : "Inside toString" printed twice.
 * Algorithm        : Override toString() in Marvellous and print object references.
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
        return "Inside toString";
    }
}

class ObjectToStringOverride 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        System.out.println(mobj1);
        System.out.println(mobj2);
    }
}
