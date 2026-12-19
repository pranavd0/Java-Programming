/*
 * File Name        : ObjectEqualsSameReference.java
 * Description      : Demonstrates default Object.equals() returning true when two references point to the same object.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Objects are equal
 * Algorithm        : Assign mobj2 = mobj1 and compare references using equals().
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

class ObjectEqualsSameReference 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = mobj1;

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
