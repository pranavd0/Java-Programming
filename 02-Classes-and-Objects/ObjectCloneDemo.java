/*
 * File Name        : ObjectCloneDemo.java
 * Description      : Demonstrates object cloning using the Cloneable interface and Object.clone().
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : 11 : 21 printed for both original and cloned objects.
 * Algorithm        : Implement Cloneable, override clone() calling super.clone(), and cast cloned object.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Marvellous implements Cloneable
{
    public int i,j;
    
    public Marvellous(int a, int b)
    {
        this.i=a;
        this.j=b;
    }

    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}

class ObjectCloneDemo 
{
    public static void main(String A[]) throws Exception
    {
        Marvellous mobj1 = new Marvellous(11,21);

        Marvellous mobj2 = (Marvellous)mobj1.clone();

        System.out.println(mobj1.i+" : "+mobj1.j);
        System.out.println(mobj2.i+" : "+mobj2.j);
    }
}
