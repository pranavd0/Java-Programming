/*
 * File Name        : ObjectEqualsNewInstances.java
 * Description      : Demonstrates default Object.equals() behavior comparing two distinct instances by reference.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Objects are not equal
 * Algorithm        : Create two separate Marvellous objects with identical values and compare via equals().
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
}

class ObjectEqualsNewInstances 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        if(mobj1.equals(mobj2))
        {
            System.out.println("Objects are equal");
        }
        else
        {
            System.out.println("Objects are not equal");
        }
    }
}
