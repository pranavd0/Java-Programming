/*
 * File Name        : ObjectFinalizeDemo.java
 * Description      : Demonstrates overriding Object.finalize() and requesting garbage collection via System.gc().
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : End of Main (and optionally "Inside finalize" if GC executes finalize).
 * Algorithm        : Nullify object references and invoke System.gc().
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 * Assumptions      : finalize() is deprecated in modern JDKs and GC timing is non-deterministic.
 */

class Marvellous
{
    public int i,j;
    
    public Marvellous(int a, int b)
    {
        this.i=a;
        this.j=b;
    }

    protected void finalize()
    {
        System.out.println("Inside finalize");
    }
}

class ObjectFinalizeDemo 
{
    public static void main(String A[])
    {
        Marvellous mobj1 = new Marvellous(11, 21);
        Marvellous mobj2 = new Marvellous(11, 21);

        mobj1 = null;
        mobj2 = null;

        System.gc();

        System.out.println("End of Main");
    }
}
