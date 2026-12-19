/*
 * File Name        : ObjectGetClassDemo.java
 * Description      : Demonstrates retrieving runtime class metadata using Object.getClass().
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : class Marvellous printed for both object instances.
 * Algorithm        : Create two Marvellous instances and call getClass() on each.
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

class ObjectGetClassDemo 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        System.out.println(mobj1.getClass());
        System.out.println(mobj2.getClass());
    }
}
