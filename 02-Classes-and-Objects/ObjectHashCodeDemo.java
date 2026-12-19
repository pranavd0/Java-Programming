/*
 * File Name        : ObjectHashCodeDemo.java
 * Description      : Demonstrates default Object.hashCode() values for distinct object instances.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Two distinct integer hash codes for mobj1 and mobj2.
 * Algorithm        : Create two Marvellous instances and print their hashCode() values.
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

class ObjectHashCodeDemo
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        System.out.println(mobj1.hashCode());
        System.out.println(mobj2.hashCode());
    }
}
