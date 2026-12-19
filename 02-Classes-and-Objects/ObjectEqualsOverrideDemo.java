/*
 * File Name        : ObjectEqualsOverrideDemo.java
 * Description      : Demonstrates overriding Object.equals(Object) to perform value-based object comparison.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Objects are not equal (comparing (11, 21) vs (11, 22)).
 * Algorithm        : Override equals(Object) to cast and compare fields i and j.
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

    public boolean equals(Object obj2)
    {
        Marvellous temp = (Marvellous)obj2;

        if((this.i == temp.i) && (this.j == temp.j))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class ObjectEqualsOverrideDemo
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 22);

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
