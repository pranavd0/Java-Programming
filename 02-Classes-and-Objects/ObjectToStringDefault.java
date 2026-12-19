/*
 * File Name        : ObjectToStringDefault.java
 * Description      : Demonstrates default Object.toString() output when printing object references.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : ClassName@hexHashCode strings for both objects.
 * Algorithm        : Pass object references directly to System.out.println().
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

class ObjectToStringDefault 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        System.out.println(mobj1);
        System.out.println(mobj2);
    }
}
